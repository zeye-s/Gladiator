package net.ammiss1.gladiator.client;

import com.geckolib.animatable.client.GeoRenderProvider;
import com.geckolib.renderer.GeoArmorRenderer;
import com.google.common.base.Suppliers;
import com.ibm.icu.text.Normalizer;
import net.ammiss1.gladiator.Gladiator;
import net.ammiss1.gladiator.items.ChampionArmorItem;
import net.ammiss1.gladiator.items.ModItems;
import net.ammiss1.gladiator.items.WarriorChestplateItem;
import net.ammiss1.gladiator.items.WarriorHelmetItem;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.equipment.ShieldModel;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.function.Supplier;


public class GladiatorClient implements ClientModInitializer {
	public static final ModelLayerLocation CHAMPION_SHIELD =
			new ModelLayerLocation(Gladiator.id("champion_shield"), "main");

	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		//warrior
		ModItems.WARRIOR_HELMET.geoRenderProvider.setValue(
				new GeoRenderProvider() {
					private final Supplier<GeoArmorRenderer<WarriorHelmetItem, HumanoidRenderState>> renderer =
							Suppliers.memoize(() ->
									new GeoArmorRenderer<>(
											ModItems.WARRIOR_HELMET
									));

					@Override
					public @Nullable GeoArmorRenderer<?, ?> getGeoArmorRenderer(
							ItemStack itemStack,
							EquipmentSlot equipmentSlot) {

						return this.renderer.get();
					}
				}
		);
		ModItems.WARRIOR_CHESTPLATE.geoRenderProvider.setValue(
				new GeoRenderProvider() {
					private final Supplier<GeoArmorRenderer<WarriorChestplateItem, HumanoidRenderState>> renderer =
							Suppliers.memoize(WarriorChestplateRenderer::new);

					@Override
					public @Nullable GeoArmorRenderer<?, ?> getGeoArmorRenderer(
							ItemStack itemStack,
							EquipmentSlot equipmentSlot) {

						return this.renderer.get();
					}
				}
		);


		//champion
		ModItems.CHAMPION_HELMET.geoRenderProvider.setValue(
				new GeoRenderProvider() {
					private final Supplier<GeoArmorRenderer<ChampionArmorItem, HumanoidRenderState>> renderer =
							Suppliers.memoize(ChampionArmorRenderer::new);

					@Override
					public @Nullable GeoArmorRenderer<?, ?> getGeoArmorRenderer(
							ItemStack itemStack,
							EquipmentSlot equipmentSlot) {

						return this.renderer.get();
					}
				}
		);
		ModItems.CHAMPION_CHESTPLATE.geoRenderProvider.setValue(
				new GeoRenderProvider() {
					private final Supplier<GeoArmorRenderer<ChampionArmorItem, HumanoidRenderState>> renderer =
							Suppliers.memoize(ChampionArmorRenderer::new);

					@Override
					public @Nullable GeoArmorRenderer<?, ?> getGeoArmorRenderer(
							ItemStack itemStack,
							EquipmentSlot equipmentSlot) {

						return this.renderer.get();
					}
				}
		);
		ModItems.CHAMPION_LEGGING.geoRenderProvider.setValue(
				new GeoRenderProvider() {
					private final Supplier<GeoArmorRenderer<ChampionArmorItem, HumanoidRenderState>> renderer =
							Suppliers.memoize(ChampionArmorRenderer::new);

					@Override
					public @Nullable GeoArmorRenderer<?, ?> getGeoArmorRenderer(
							ItemStack itemStack,
							EquipmentSlot equipmentSlot) {

						return this.renderer.get();
					}
				}
		);
		ModItems.CHAMPION_BOOTS.geoRenderProvider.setValue(
				new GeoRenderProvider() {
					private final Supplier<GeoArmorRenderer<ChampionArmorItem, HumanoidRenderState>> renderer =
							Suppliers.memoize(ChampionArmorRenderer::new);

					@Override
					public @Nullable GeoArmorRenderer<?, ?> getGeoArmorRenderer(
							ItemStack itemStack,
							EquipmentSlot equipmentSlot) {

						return this.renderer.get();
					}
				}
		);
	}}