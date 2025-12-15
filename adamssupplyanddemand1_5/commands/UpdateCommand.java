package me.comradam.adamssupplyanddemand1_5.commands;

import com.mojang.brigadier.CommandDispatcher;
import me.comradam.adamssupplyanddemand1_5.AdamsSupplyAndDemand;
import me.comradam.adamssupplyanddemand1_5.util.ItemStats;
import me.comradam.adamssupplyanddemand1_5.util.ItemStatsList;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class UpdateCommand {

    public UpdateCommand(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("asad").requires(source -> source.hasPermission(4)).then(Commands.literal("update").executes((command) -> {
            return update();
        })));
    }

    public int update() {
        AdamsSupplyAndDemand.LOGGER.info("-----------------------------------------------");

        for (ItemStats is : ItemStatsList.list) {
            double n = Math.max(is.getIntercept() + ((is.getCount() / 64) * is.getSlope()), 1);
            is.setPrice(n);

            /*
            bevel = 8 spurs
            sprocket = 2 bevels
            cog = 4 sprockets
            crown = 8 cogs
            sun = 8 crowns
             */

            int price = (int) Math.round(n);
            int suns, crowns, cogs, sprockets, bevels, spurs;

            suns = price / 4096;
            crowns = price % 4096;
            crowns /= 512;
            cogs = price % 512;
            cogs /= 64;
            sprockets = price % 64;
            sprockets /= 16;
            bevels = price % 16;
            bevels /= 8;
            spurs = price % 8;

            int r = (int) Math.min((Math.random() * 14), 6);
            int neg = (int) Math.min(((Math.random() * 2)), 1);
            if (neg == 1) {
                r = -r;
            }

            double b = r * (is.getInitPrice() / 20);
            is.shiftIntercept(b);

            AdamsSupplyAndDemand.LOGGER.info(is.getItem().toString() + " (price: " + suns + " suns, " + crowns + " crowns, " +
                    +cogs + " cogs, " + sprockets + " sprockets, " + bevels + " bevels, " + spurs + " spurs) \n(curve shifted by: " + b + ")");
        }

        AdamsSupplyAndDemand.LOGGER.info("-----------------------------------------------");

        ItemStatsList.resetCount();
        return 1;
    }
}
