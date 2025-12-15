package me.comradam.adamssupplyanddemand1_5.events;

import me.comradam.adamssupplyanddemand1_5.AdamsSupplyAndDemand;
import me.comradam.adamssupplyanddemand1_5.commands.ResetCommand;
import me.comradam.adamssupplyanddemand1_5.commands.UpdateCommand;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.server.command.ConfigCommand;

@Mod.EventBusSubscriber(modid = AdamsSupplyAndDemand.MOD_ID)
public class ModEvents {

    @SubscribeEvent
    public static void onCommandsRegister(RegisterCommandsEvent event) {
        new UpdateCommand(event.getDispatcher());
        new ResetCommand(event.getDispatcher());

        ConfigCommand.register(event.getDispatcher());
    }
}
