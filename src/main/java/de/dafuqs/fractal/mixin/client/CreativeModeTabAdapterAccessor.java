package de.dafuqs.fractal.mixin.client;

import de.dafuqs.fractal.interfaces.*;
import net.fabricmc.api.*;
import net.minecraft.world.item.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.*;

@Environment(EnvType.CLIENT)
@Mixin(targets = "net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen$CreativeModeTabAdapter")
public interface CreativeModeTabAdapterAccessor extends ICreativeModeTabAdapter {
    @Override
    @Accessor("tab")
    CreativeModeTab fractal$getCreativeTab();
}