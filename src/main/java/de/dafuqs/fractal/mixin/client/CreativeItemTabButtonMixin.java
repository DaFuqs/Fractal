package de.dafuqs.fractal.mixin.client;

import de.dafuqs.fractal.api.*;
import de.dafuqs.fractal.interfaces.*;
import net.fabricmc.api.*;
import net.minecraft.client.gui.components.*;
import net.minecraft.resources.*;
import net.minecraft.world.item.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;

@Environment(EnvType.CLIENT)
@Mixin(ItemTabButton.class)
public abstract class CreativeItemTabButtonMixin {
    @ModifyArg(method = "extractWidgetRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V"), index = 1)
    private Identifier fractal$injectCustomTabTexture(Identifier original) {
        ItemTabButton button = (ItemTabButton) (Object) this;
        if (!(button.tab() instanceof ICreativeModeTabAdapter accessor)) {
            return original;
        }
        CreativeModeTab creativeModeTab = accessor.fractal$getCreativeTab();
        if (!(creativeModeTab instanceof ICreativeTabParent parent)) {
            return original;
        }
        CreativeSubTab subTab = parent.fractal$getSelectedChild();
        if (subTab == null || subTab.getStyle() == null) {
            return original;
        }

        CreativeSubTabStyle style = subTab.getStyle();
        boolean onTop = creativeModeTab.row() == CreativeModeTab.Row.TOP;
        boolean isSelected = button.isSelected();

        Identifier texture = onTop
                ? isSelected ? creativeModeTab.column() == 0 ? style.tabTopFirstSelectedTexture() : style.tabTopSelectedTexture() : style.tabTopUnselectedTexture()
                : isSelected ? creativeModeTab.column() == 0 ? style.tabBottomFirstSelectedTexture() : style.tabBottomSelectedTexture() : style.tabBottomUnselectedTexture();

        return texture == null ? original : texture;
    }
}