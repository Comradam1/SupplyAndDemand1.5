package me.comradam.adamssupplyanddemand1_5.commands;

import com.mojang.brigadier.CommandDispatcher;
import me.comradam.adamssupplyanddemand1_5.util.ItemStatsList;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class ResetCommand {

    public ResetCommand(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("asad").requires(source -> source.hasPermission(4)).then(Commands.literal("reset").executes((command) -> {
            return ItemStatsList.reset();
        })));
    }
}
