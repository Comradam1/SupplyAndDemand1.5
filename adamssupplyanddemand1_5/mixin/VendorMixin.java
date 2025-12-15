package me.comradam.adamssupplyanddemand1_5.mixin;

import dev.ithundxr.createnumismatics.content.vendor.VendorBlockEntity;
import me.comradam.adamssupplyanddemand1_5.util.ItemStatsList;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VendorBlockEntity.class)
public class VendorMixin {
    private int count = 0;
    private Item item;
    private ItemStack handStack;

    @Inject(at = @At("HEAD"), method = "tryBuyFrom", remap = false)
    private void buyStart(Player player, InteractionHand hand, CallbackInfo ci) {
        handStack = player.getItemInHand(hand);
        count = handStack.getCount();
        item = handStack.getItem();
    }

    @Inject(at = @At("RETURN"), method = "tryBuyFrom", remap = false)
    private void buyEnd(Player player, InteractionHand hand, CallbackInfo ci) {
        handStack = player.getItemInHand(hand);

        if (!handStack.getItem().toString().equals("air") && !handStack.getItem().toString().equals("spur")
                && !handStack.getItem().toString().equals("bevel") && !handStack.getItem().toString().equals("sprocket")
                && !handStack.getItem().toString().equals("cog") && !handStack.getItem().toString().equals("crown")
                && !handStack.getItem().toString().equals("sun")) {

            count -= handStack.getCount();
        }

        ItemStatsList.add(item, count);
    }
}
