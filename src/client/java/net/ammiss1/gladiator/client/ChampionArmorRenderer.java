package net.ammiss1.gladiator.client;


import com.geckolib.model.DefaultedGeoModel;
import com.geckolib.renderer.GeoArmorRenderer;
import net.ammiss1.gladiator.items.ChampionArmorItem;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

public class ChampionArmorRenderer extends GeoArmorRenderer<ChampionArmorItem, HumanoidRenderState > {
    public ChampionArmorRenderer() {
        super(new DefaultedGeoModel<ChampionArmorItem>(
                (Identifier.fromNamespaceAndPath
                        ("gladiator", "champion_armor"))) {
            @Override
            protected String subtype () {
                return "armor";
            }
        });
    }

}
