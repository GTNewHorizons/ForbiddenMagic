package fox.spiteful.forbidden.mixins.early;

import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import fox.spiteful.forbidden.Config;
import fox.spiteful.forbidden.items.ForbiddenItems;

@Mixin(EntityAIMate.class)
public class MixinEntityAIMate_LustShard {

    @Shadow
    private EntityAnimal theAnimal;

    // Injected at the call, so mating tasks that override spawnBaby are included.
    @Inject(
            method = "updateTask",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/ai/EntityAIMate;spawnBaby()V",
                    shift = At.Shift.AFTER))
    private void forbiddenmagic$dropLustShard(CallbackInfo ci) {
        // The parents only get their breeding cooldown when a baby was born.
        if (!Config.noLust && theAnimal.getGrowingAge() > 0
                && theAnimal.worldObj.provider.dimensionId == -1
                && theAnimal.getRNG().nextInt(3) == 0) {
            theAnimal.entityDropItem(new ItemStack(ForbiddenItems.deadlyShards, 1, 4), 0.0F);
        }
    }
}
