package com.friendlybeacons.compat;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Mob;
import net.neoforged.fml.ModList;

/**
 * Dread Patch: mobs a player raises with its spells (Summon Court, the dread phantoms, Summon Dread Fish,
 * Summon Dread Beast) are monsters by class but fight for their caster. Dread Patch marks every summon with
 * {@link #EXPIRES_KEY} in its persistent data, and a mob's own summons (Syndrigossa's) also with
 * {@link #UNBOUND_KEY}. Read by key, so there's no compile dependency on Dread Patch.
 */
public final class DreadPatchCompat {
    private static final String EXPIRES_KEY = "dreadpatch:court_expires";
    private static final String UNBOUND_KEY = "dreadpatch:court_unbound";
    private static final boolean LOADED = ModList.get().isLoaded("dreadpatch");

    private DreadPatchCompat() {
    }

    /** Whether {@code mob} is a Dread Patch summon raised by a player (not by a mob). Server side only. */
    public static boolean isPlayerSummon(Mob mob) {
        if (!LOADED) return false;
        CompoundTag data = mob.getPersistentData();
        return data.contains(EXPIRES_KEY) && !data.getBoolean(UNBOUND_KEY);
    }
}
