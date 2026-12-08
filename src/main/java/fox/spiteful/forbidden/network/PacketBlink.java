package fox.spiteful.forbidden.network;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import fox.spiteful.forbidden.items.wands.ItemFocusBlink;
import io.netty.buffer.ByteBuf;
import thaumcraft.common.items.wands.ItemWandCasting;

/**
 * Sent by the client when it casts Blink
 */
public class PacketBlink implements IMessage {

    private float yaw, pitch;

    @SuppressWarnings("unused")
    public PacketBlink() {}

    public PacketBlink(float yaw, float pitch) {
        this.yaw = yaw;
        this.pitch = pitch;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        yaw = buf.readFloat();
        pitch = buf.readFloat();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeFloat(yaw);
        buf.writeFloat(pitch);
    }

    public static class Handler implements IMessageHandler<PacketBlink, IMessage> {

        @Override
        public IMessage onMessage(PacketBlink msg, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            ItemStack stack = player.getCurrentEquippedItem();
            ItemFocusBlink focus = blinkFocus(stack);
            if (focus == null || !Float.isFinite(msg.yaw) || !Float.isFinite(msg.pitch)) return null;

            // Update to player real cast view
            player.rotationYaw = msg.yaw;
            player.rotationPitch = MathHelper.clamp_float(msg.pitch, -90, 90);

            focus.blink(stack, player.worldObj, player);
            return null;
        }

        private static ItemFocusBlink blinkFocus(ItemStack stack) {
            if (stack == null || !(stack.getItem() instanceof ItemWandCasting wand)) return null;
            return wand.getFocus(stack) instanceof ItemFocusBlink blink ? blink : null;
        }
    }
}
