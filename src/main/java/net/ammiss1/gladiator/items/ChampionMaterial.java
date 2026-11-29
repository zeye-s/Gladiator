package net.ammiss1.gladiator.items;

import net.ammiss1.gladiator.Gladiator;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import java.util.Map;

public class ChampionMaterial {
    public static final int BASE_DURABILITY= 415;

    public static final ResourceKey<EquipmentAsset> CHAMPION_ARMOR_MATERIAL_KEY =
            ResourceKey.create(EquipmentAssets.ROOT_ID, Gladiator.id("champion"));

    public static final TagKey<Item> REPAIRS_CHAMPION_ARMOR =
            TagKey.create(BuiltInRegistries.ITEM.key(), Gladiator.id("repairs_champion_armor"));

    public static final ArmorMaterial INSTANCE = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(
                    ArmorType.HELMET, 4,
                    ArmorType.CHESTPLATE, 9,
                    ArmorType.LEGGINGS, 7,
                    ArmorType.BOOTS, 4
            ),
            15,
            SoundEvents.ARMOR_EQUIP_GOLD,
            2.0F,
            15.0F,
            REPAIRS_CHAMPION_ARMOR,
            CHAMPION_ARMOR_MATERIAL_KEY
    );
}
