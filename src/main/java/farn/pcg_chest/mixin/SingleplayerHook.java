package farn.pcg_chest.mixin;

import farn.pcg_chest.PCGChest;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.SingleplayerInteractionManager;
import net.minecraft.world.World;
import net.minecraft.world.dimension.OverworldDimension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(SingleplayerInteractionManager.class)
public class SingleplayerHook {

    @Inject(method = "setWorld", at = @At("TAIL"))
    public void pcg_newWorld(World world, CallbackInfo ci) {
        if(world.newWorld && !world.isRemote && world.dimension instanceof OverworldDimension) {
            PCGChest.initChest(world);
        }
    }
}
