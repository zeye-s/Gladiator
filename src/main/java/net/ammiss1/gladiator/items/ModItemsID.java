package net.ammiss1.gladiator.items;

import net.ammiss1.gladiator.Gladiator;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.world.item.Item;


public class ModItemsID {
    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, Gladiator.id(name));
    }

    public static final ResourceKey<Item> WARRIOR_HELMET = create("warrior_helmet");
    public static final ResourceKey<Item> WARRIOR_CHESTPLATE = create("warrior_chestplate");

    public static final ResourceKey<Item> CHAMPION_HELMET = create("champion_helmet");
    public static final ResourceKey<Item> CHAMPION_CHESTPLATE = create("champion_chestplate");
    public static final ResourceKey<Item> CHAMPION_LEGGING = create("champion_legging");
    public static final ResourceKey<Item> CHAMPION_BOOTS = create("champion_boots");

    public static final ResourceKey<Item> CHAMPION_SHIELD = create("champion_shield");
}
