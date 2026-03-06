package com.example;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.FuelRegistryEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

import java.util.function.Function;

public class ModItems {
        public static final TagKey<Item> REPAIRS_SUSPICIOUS_TOOL = TagKey.create(
                        Registries.ITEM,
                        Identifier.fromNamespaceAndPath(ExampleMod.MOD_ID, "repairs_suspicious_tool"));

        public static final ToolMaterial SUSPICIOUS_TOOL_MATERIAL = new ToolMaterial(
                        BlockTags.SWORD_INSTANTLY_MINES,
                        60,
                        2.0f,
                        0f,
                        15,
                        REPAIRS_SUSPICIOUS_TOOL);

        public static final ToolMaterial SUSPICIOUS_GOLD_TOOL_MATERIAL = new ToolMaterial(
                        BlockTags.INCORRECT_FOR_GOLD_TOOL,
                        32,
                        12.0f,
                        0f,
                        22,
                        REPAIRS_SUSPICIOUS_TOOL);

        public static final Item SUSPICIOUS_SUBSTANCE = register("suspicious_substance", Item::new,
                        new Item.Properties());
        public static final Item HOLZNUNCHAKU = register("holznunchaku",
                        (properties) -> new Item(properties.sword(SUSPICIOUS_TOOL_MATERIAL, 3f, -2.4f)),
                        new Item.Properties());
        public static final Item GOLDNUNCHAKU = register("nunchaku_gold",
                        LightningSwordItem::new,
                        new Item.Properties().sword(SUSPICIOUS_GOLD_TOOL_MATERIAL, 3f, -2.4f));
        public static final Item DIAMONDNUNCHAKU = register("nunchaku_diamond",
                        Item::new,
                        new Item.Properties().spear(ToolMaterial.DIAMOND, 5f, -2.8f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f,
                                        0.0f));
        public static final Item NETHERITERUNCHAKU = register("nunchaku_netherite",
                        FireAspectSpearItem::new,
                        new Item.Properties().spear(ToolMaterial.NETHERITE, 6f, -2.6f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f,
                                        0.0f, 0.0f));

        public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory,
                        Item.Properties settings) {
                ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM,
                                Identifier.fromNamespaceAndPath(ExampleMod.MOD_ID, name));
                T item = itemFactory.apply(settings.setId(itemKey));
                Registry.register(BuiltInRegistries.ITEM, itemKey, item);
                return item;
        }

        public static void initialize() {
                // Add the item to the Ingredients creative tab
                ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
                                .register(entries -> entries.accept(SUSPICIOUS_SUBSTANCE));

                // Add the sword to the Combat creative tab
                ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT)
                                .register(entries -> {
                                        entries.accept(HOLZNUNCHAKU);
                                        entries.accept(GOLDNUNCHAKU);
                                        entries.accept(DIAMONDNUNCHAKU);
                                        entries.accept(NETHERITERUNCHAKU);
                                });

                // Register as fuel (30 seconds = 600 ticks, since 20 ticks = 1 second)
                FuelRegistryEvents.BUILD.register((builder, context) -> {
                        builder.add(SUSPICIOUS_SUBSTANCE, 30 * 20);
                });
        }

}
