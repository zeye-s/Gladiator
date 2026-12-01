package net.ammiss1.gladiator.items;

import net.ammiss1.gladiator.Gladiator;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;


public class ModItems {
    public static <I extends Item>I register
            (ResourceKey<Item> itemKey, Function<Item.Properties, I> itemFactory, Item.Properties settings){
        I item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    //warrior
    public static final WarriorHelmetItem WARRIOR_HELMET = register(
            ModItemsID.WARRIOR_HELMET,
            WarriorHelmetItem::new,
            new Item.Properties().humanoidArmor(WarriorMaterial.INSTANCE, ArmorType.HELMET)
                    .durability(ArmorType.HELMET.getDurability(WarriorMaterial.BASE_DURABILITY)
    ));
    public static final WarriorChestplateItem WARRIOR_CHESTPLATE = register(
            ModItemsID.WARRIOR_CHESTPLATE,
            WarriorChestplateItem::new,
            new Item.Properties().humanoidArmor(WarriorMaterial.INSTANCE, ArmorType.CHESTPLATE)
                    .durability((ArmorType.CHESTPLATE.getDurability((WarriorMaterial.BASE_DURABILITY * 2))))
    );

    //champion
    public static final ChampionArmorItem CHAMPION_HELMET = register(
            ModItemsID.CHAMPION_HELMET,
            ChampionArmorItem::new,
            new Item.Properties().humanoidArmor(ChampionMaterial.INSTANCE, ArmorType.HELMET)
                    .durability((ArmorType.HELMET.getDurability((ChampionMaterial.BASE_DURABILITY))))
    );
    public static final ChampionArmorItem CHAMPION_CHESTPLATE = register(
            ModItemsID.CHAMPION_CHESTPLATE,
            ChampionArmorItem::new,
            new Item.Properties().humanoidArmor(ChampionMaterial.INSTANCE, ArmorType.CHESTPLATE)
                    .durability((ArmorType.CHESTPLATE.getDurability((ChampionMaterial.BASE_DURABILITY * 2))))
    );
    public static final ChampionArmorItem CHAMPION_LEGGING = register(
            ModItemsID.CHAMPION_LEGGING,
            ChampionArmorItem::new,
            new Item.Properties().humanoidArmor(ChampionMaterial.INSTANCE, ArmorType.LEGGINGS)
                    .durability((ArmorType.LEGGINGS.getDurability((int)(ChampionMaterial.BASE_DURABILITY * 1.6))))
    );
    public static final ChampionArmorItem CHAMPION_BOOTS = register(
            ModItemsID.CHAMPION_BOOTS,
            ChampionArmorItem::new,
            new Item.Properties().humanoidArmor(ChampionMaterial.INSTANCE, ArmorType.BOOTS)
                    .durability((ArmorType.BOOTS.getDurability((ChampionMaterial.BASE_DURABILITY))))
    );


    //tools
    public static final Item CHAMPION_SHIELD = register(
            ModItemsID.CHAMPION_SHIELD,
            ShieldItem::new,
            new Item.Properties().durability(436)
                    .component(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY)
                    .repairable(ChampionMaterial.REPAIRS_CHAMPION_ARMOR)
                    .equippableUnswappable(EquipmentSlot.OFFHAND)
                    .delayedComponent(DataComponents.BLOCKS_ATTACKS, context ->
                    new BlocksAttacks(0.10F, 1.0F,
                            List.of(new BlocksAttacks.DamageReduction(90.0F, Optional.empty(),0.0F, 1.0F)),
                            new BlocksAttacks.ItemDamageFunction(3.0F, 1.0F, 1.0F), Optional.of(context.getOrThrow(DamageTypeTags.BYPASSES_SHIELD)),
                            Optional.of(SoundEvents.SHIELD_BLOCK), Optional.of(SoundEvents.SHIELD_BREAK)))
                    .component(DataComponents.BREAK_SOUND, SoundEvents.SHIELD_BREAK)
    );


    public static void Initialize(){
        //warrior
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register((creativeTab) -> creativeTab.accept(ModItems.WARRIOR_HELMET));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register((creativeTab)-> creativeTab.accept(ModItems.WARRIOR_CHESTPLATE));


        //champion
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register((creativeTab)-> creativeTab.accept(ModItems.CHAMPION_HELMET));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register((creativeTab)-> creativeTab.accept(ModItems.CHAMPION_CHESTPLATE));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register((creativeTab)-> creativeTab.accept(ModItems.CHAMPION_LEGGING));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register((creativeTab)-> creativeTab.accept(ModItems.CHAMPION_BOOTS));

        //tools
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register((creativeTab)-> creativeTab.accept(ModItems.CHAMPION_SHIELD));

    }
}
