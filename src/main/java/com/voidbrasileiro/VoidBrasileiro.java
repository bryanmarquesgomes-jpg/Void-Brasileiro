package com.voidbrasileiro;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class VoidBrasileiro implements ModInitializer {
    public static final String MOD_ID = "void_brasileiro";

    public static final Block BLOCO_CORROMPIDO = new Block(FabricBlockSettings.copyOf(Blocks.OBSIDIAN).strength(10.0f, 1200.0f));

    public static final Item QUINDIM = new Item(new FabricItemSettings().food(new FoodProperties.Builder()
            .nutrition(5).saturationMod(0.6f).alwaysEat()
            .effect(new MobEffectInstance(MobEffects.GLOWING, 400, 0), 1.0f)
            .effect(new MobEffectInstance(MobEffects.LUCK, 1200, 0), 1.0f).build()));

    public static final Item COCADA = new Item(new FabricItemSettings().food(new FoodProperties.Builder()
            .nutrition(6).saturationMod(0.7f)
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0), 1.0f).build()));

    public static final Item BRIGADEIRO_COLHER = new Item(new FabricItemSettings().food(new FoodProperties.Builder()
            .nutrition(7).saturationMod(0.8f).alwaysEat()
            .effect(new MobEffectInstance(MobEffects.REGENERATION, 200, 1), 1.0f).build()));

    public static final Item PE_DE_MOLEQUE = new Item(new FabricItemSettings().food(new FoodProperties.Builder()
            .nutrition(6).saturationMod(0.8f).alwaysEat()
            .effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1200, 1), 1.0f).build()));

    @Override
    public void onInitialize() {
        Registry.register(BuiltInRegistries.BLOCK, new ResourceLocation(MOD_ID, "bloco_corrompido"), BLOCO_CORROMPIDO);
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(MOD_ID, "bloco_corrompido"), new BlockItem(BLOCO_CORROMPIDO, new FabricItemSettings()));

        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(MOD_ID, "quindim"), QUINDIM);
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(MOD_ID, "cocada"), COCADA);
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(MOD_ID, "brigadeiro_colher"), BRIGADEIRO_COLHER);
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(MOD_ID, "pe_de_moleque"), PE_DE_MOLEQUE);

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, new ResourceLocation(MOD_ID, "aba_void_brasileiro"),
                FabricItemGroup.builder()
                        .title(Component.literal("Void Brasileiro"))
                        .icon(() -> new ItemStack(BLOCO_CORROMPIDO))
                        .displayItems((context, entries) -> {
                            entries.accept(BLOCO_CORROMPIDO);
                            entries.accept(QUINDIM);
                            entries.accept(COCADA);
                            entries.accept(BRIGADEIRO_COLHER);
                            entries.accept(PE_DE_MOLEQUE);
                        }).build());
    }
}
