package farn.pcg_chest.mixin;

import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static farn.pcg_chest.world.ChestGenerator.*;

@Mixin(World.class)
public class WorldMixin {

    @Inject(method="prepareWeather", at = @At("TAIL"))
    public void pcg_chest_initWorld(CallbackInfo ci) {
        World world = (World)(Object)this;
        if(spawnable(world)) generate(world);
    }
}
