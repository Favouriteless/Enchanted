package net.favouriteless.enchanted.api.brewing;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * A custom brew effect placed on the cauldron's brewing map.
 */
public interface BrewEffect {

    /**
     * Called when a brew is consumed by an entity.
     */
    void onConsumed(Entity entity, int strength);

    /**
     * Called when a brew hits an entity in-world.
     */
    void onSplashed(Entity entity, SplashType type, int strength);

    /**
     * Called when a brew lands on a block or entity.
     */
    void onSplashed(Level level, Vec3 pos, SplashType type, int strength);


    /**
     * Represents a type of splash effect, determined by the type of brew being splashed.
     * <p>
     * <b>IMPORTANT:</b> New splash types may be added in the future. Implementers should provide a sensible default
     * case, such as {@link SplashType#SPLASH}.
     * </p>
     */
    enum SplashType {
        /**
         * Standard splash potion behaviour, as with vanilla splash potions.
         */
        SPLASH,
        /**
         * Creates a lingering cloud of gas which can fill spaces, affecting any entity standing in it.
         */
        GAS,
        /**
         * Creates a pool on the floor, affecting any entity standing in it.
         */
        POOL
    }

}
