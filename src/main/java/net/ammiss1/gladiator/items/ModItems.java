package net.ammiss1.gladiator.items;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;

import java.util.function.Function;


public class ModItems {
    public static <I extends Item>I register
            (ResourceKey<Item> itemKey, Function<Item.Properties, I> itemFactory, Item.Properties settings){
        I item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }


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
    )

    public static void Initialize(){
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register((creativeTab) -> creativeTab.accept(ModItems.WARRIOR_HELMET));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register((creativeTab)-> creativeTab.accept(ModItems.WARRIOR_CHESTPLATE));
    }
}
