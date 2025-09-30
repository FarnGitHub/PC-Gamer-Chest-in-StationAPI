package farn.pcg_chest.mixin;

import farn.pcg_chest.PCGChest;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.World;
import net.minecraft.world.dimension.Dimension;
import net.minecraft.world.dimension.OverworldDimension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.SERVER)
@Mixin(World.class)
public class MultiplayerHook {

    World self = (World) (Object) this;

    @Inject(method="prepareWeather", at = @At("TAIL"))
    public void initMPWorld(CallbackInfo ci) {
        if(self.newWorld && !self.isRemote && self.dimension instanceof OverworldDimension) {
            PCGChest.initChest(self);
        }
    }
}
