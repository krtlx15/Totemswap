package com.yusuf.totemswap.mixin;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Envanterde (E ekrani) totemin ustune shift + sol tik yapinca,
 * tiklamayi F tusuna basmis gibi "sol ele degistir" (SWAP, buton 40) tiklamasina cevirir.
 */
@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {

    @Shadow
    protected abstract void onMouseClick(Slot slot, int slotId, int button, SlotActionType actionType);

    @Inject(method = "onMouseClick", at = @At("HEAD"), cancellable = true)
    private void totemswap$shiftClickTotem(Slot slot, int slotId, int button, SlotActionType actionType, CallbackInfo ci) {
        // sadece shift + SOL tik
        if (actionType != SlotActionType.QUICK_MOVE || button != 0) {
            return;
        }
        // sadece oyuncu envanteri ekrani (sandik vb. degil)
        if (!((Object) this instanceof InventoryScreen)) {
            return;
        }
        // sadece envanter (9-35) ve hotbar (36-44); zirh, craft ve sol el slotuna dokunma
        if (slot == null || slotId < 9 || slotId > 44) {
            return;
        }
        if (!slot.getStack().isOf(Items.TOTEM_OF_UNDYING)) {
            return;
        }
        // F tusuyla ayni islem: sol elle yer degistir
        this.onMouseClick(slot, slotId, 40, SlotActionType.SWAP);
        ci.cancel();
    }
}
