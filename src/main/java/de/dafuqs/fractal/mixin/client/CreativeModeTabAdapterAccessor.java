package de.dafuqs.fractal.mixin.client;

import de.dafuqs.fractal.interfaces.*;
import net.minecraft.world.item.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.*;

@Mixin(targets = "net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen$CreativeModeTabAdapter")
public interface CreativeModeTabAdapterAccessor extends ICreativeModeTabAdapter {
    @Override
    @Accessor("tab")
    CreativeModeTab fractal$getCreativeTab();
}