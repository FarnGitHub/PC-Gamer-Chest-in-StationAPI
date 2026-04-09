package farn.pcg_chest.compat;

import com.matthewperiut.retrocommands.api.Command;
import com.matthewperiut.retrocommands.api.CommandRegistry;
import com.matthewperiut.retrocommands.util.SharedCommandSource;
import farn.pcg_chest.world.ChestGenerator;
import net.minecraft.util.math.BlockPos;

public class RegenCommand implements Command {
    @Override
    public void command(SharedCommandSource sharedCommandSource, String[] strings) {
        BlockPos chestPos = ChestGenerator.generate(sharedCommandSource.getPlayer().world);
        if(chestPos != null)
            sharedCommandSource.sendFeedback("Regenerate PC Gamer's Chest at XYZ:" + chestPos.x + "/" + chestPos.y + "/" + chestPos.z);
        else
            sharedCommandSource.sendFeedback("Failed to regenerate PC Gamer's Chest");
    }

    @Override
    public void manual(SharedCommandSource sharedCommandSource) {
        sharedCommandSource.sendFeedback("Usage: /" + this.name());
        sharedCommandSource.sendFeedback("Info: Regenerate PC Gamer Demo's chest at spawn point");
    }

    @Override
    public String name() {
        return "pcgc_regen";
    }

    public static void register() {
        CommandRegistry.add(new RegenCommand());
    }
}
