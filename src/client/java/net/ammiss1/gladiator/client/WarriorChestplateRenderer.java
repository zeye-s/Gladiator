package net.ammiss1.gladiator.client;

import com.geckolib.model.DefaultedGeoModel;
import com.geckolib.renderer.GeoArmorRenderer;
import net.ammiss1.gladiator.items.WarriorChestplateItem;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

public class WarriorChestplateRenderer extends GeoArmorRenderer<WarriorChestplateItem, HumanoidRenderState > {
    public WarriorChestplateRenderer() {
        super(new DefaultedGeoModel<WarriorChestplateItem>(
                (Identifier.fromNamespaceAndPath
                        ("gladiator", "warrior_helmet"))) {
            @Override
            protected String subtype () {
            return "armor";
        }
        });
    }
}
