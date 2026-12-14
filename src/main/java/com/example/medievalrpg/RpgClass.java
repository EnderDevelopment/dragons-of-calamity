package com.example.medievalrpg;

import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

import java.util.List;

/**
 * A class grants small permanent perks. Values are deliberately modest so boss fights stay hard.
 */
public enum RpgClass {
    // Warrior: +2 hearts (4.0 points of max health)
    WARRIOR(
            List.of(),
            List.of(new AttributePerk(Attributes.MAX_HEALTH, 4.0, AttributeModifier.Operation.ADD_VALUE))
    ),
    // Mage: passive night vision
    MAGE(
            List.of(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, Integer.MAX_VALUE, 0, true, false, true)),
            List.of()
    ),
    // Ranger: passive speed I
    RANGER(
            List.of(() -> new MobEffectInstance(MobEffects.SPEED, Integer.MAX_VALUE, 0, true, false, true)),
            List.of()
    );

    private record AttributePerk(net.minecraft.core.Holder<net.minecraft.world.entity.ai.attributes.Attribute> attribute,
                                 double amount,
                                 AttributeModifier.Operation operation) {}

    private static final Identifier PERK_ID = Identifier.fromNamespaceAndPath("medievalrpg", "class_perk");

    private final List<java.util.function.Supplier<MobEffectInstance>> effects;
    private final List<AttributePerk> perks;

    RpgClass(List<java.util.function.Supplier<MobEffectInstance>> effects, List<AttributePerk> perks) {
        this.effects = effects;
        this.perks = perks;
    }

    public static RpgClass byId(String id) {
        for (RpgClass c : values()) {
            if (c.name().toLowerCase().equals(id)) {
                return c;
            }
        }
        return null;
    }

    /** Applies the class perks to a player. Idempotent: the modifier is replaced, never stacked. */
    public void apply(Player player) {
        for (java.util.function.Supplier<MobEffectInstance> supplier : effects) {
            player.addEffect(supplier.get());
        }
        for (AttributePerk perk : perks) {
            AttributeInstance instance = player.getAttribute(perk.attribute().value());
            if (instance == null) {
                continue;
            }
            instance.removeModifier(PERK_ID);
            instance.addPermanentModifier(new AttributeModifier(PERK_ID, perk.amount(), perk.operation()));
        }
    }
}
