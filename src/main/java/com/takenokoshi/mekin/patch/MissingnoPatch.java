package com.takenokoshi.mekin.patch;

import net.minecraft.resources.ResourceLocation;

/**
 * Reconstructed from the released 1.1.2 jar (com/takenokoshi/mekin/patch/MissingnoPatch.class).
 * <p>
 * The class is currently referenced by nothing else in the sources: in the shipped jar it is dead code,
 * a leftover placeholder that resolves the {@code minecraft:missingno} id. It is restored here only so
 * that this working tree is source-complete with the jar that is installed in the pack; delete it once
 * you are sure you never need the id again.
 */
public final class MissingnoPatch {
    private MissingnoPatch() {
    }

    public static ResourceLocation getLocation() {
        return ResourceLocation.withDefaultNamespace("missingno");
    }
}
