package fox.spiteful.forbidden.mixins;

import javax.annotation.Nonnull;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;

import fox.spiteful.forbidden.Config;

public enum Mixins implements IMixins {

    CONSUMPTION_CINCTURE(new MixinBuilder().setPhase(Phase.EARLY)
            .addCommonMixins("MixinEntityPlayer_ConsumptionCincture").setApplyIf(() -> Config.consumptionCincture)),
    LUST_SHARD_BREEDING(new MixinBuilder().setPhase(Phase.EARLY).addCommonMixins("MixinEntityAIMate_LustShard"));

    private final MixinBuilder builder;

    Mixins(MixinBuilder builder) {
        this.builder = builder;
    }

    @Nonnull
    @Override
    public MixinBuilder getBuilder() {
        return builder;
    }
}
