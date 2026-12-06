package quatum.no_attackcooldowndamagedelay.events;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import quatum.no_attackcooldowndamagedelay.Config;
import quatum.no_attackcooldowndamagedelay.NoAttackCooldown_DamageDelay;

@EventBusSubscriber(modid = NoAttackCooldown_DamageDelay.MODID, bus=EventBusSubscriber.Bus.MOD)
public class ModfyItems {
    @SubscribeEvent
    public static void onModifyDefaultComponents(ModifyDefaultComponentsEvent event) {
        Config.loadDamageValues();

        Config.CustomDamageValuesValue.forEach((idString, damage) -> {
            if (damage == null) return;

            Item item = BuiltInRegistries.ITEM.get(ResourceLocation.tryParse(idString));
            if (item == Items.AIR) return;

            event.modify(item, (builder) -> builder.set(
                    DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                            .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_UUID,"Weapon modifier", damage, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).build()));
        });
    }
}
