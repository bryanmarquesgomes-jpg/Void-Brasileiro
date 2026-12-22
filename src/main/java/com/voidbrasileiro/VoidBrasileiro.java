package com.voidbrasileiro;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class VoidBrasileiro implements ModInitializer {
    public static final String MOD_ID = "void_brasileiro";

    public static final Block BLOCO_CORROMPIDO = new Block(FabricBlockSettings.copyOf(Blocks.OBSIDIAN).strength(10.0f, 1200.0f));

    public static final Item QUINDIM = new Item(new FabricItemSettings().food(new FoodComponent.Builder()
            .hunger(5).saturationModifier(0.6f).alwaysEdible()
            .statusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 400, 0), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.LUCK, 1200, 0), 1.0f).build()));

    public static final Item COCADA = new Item(new FabricItemSettings().food(new FoodComponent.Builder()
            .hunger(6).saturationModifier(0.7f)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 0), 1.0f).build()));

    public static final Item BRIGADEIRO_COLHER = new Item(new FabricItemSettings().food(new FoodComponent.Builder()
            .hunger(7).saturationModifier(0.8f).alwaysEdible()
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 200, 1), 1.0f).build()));

    public static final Item PE_DE_MOLEQUE = new Item(new FabricItemSettings().food(new FoodComponent.Builder()
            .hunger(6).saturationModifier(0.8f).alwaysEdible()
            .statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 1200, 1), 1.0f).build()));

    @Override
    public void onInitialize() {
        Registry.register(Registries.BLOCK, new Identifier(MOD_ID, "bloco_corrompido"), BLOCO_CORROMPIDO);
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "bloco_corrompido"), new BlockItem(BLOCO_CORROMPIDO, new FabricItemSettings()));

        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "quindim"), QUINDIM);
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "cocada"), COCADA);
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "brigadeiro_colher"), BRIGADEIRO_COLHER);
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "pe_de_moleque"), PE_DE_MOLEQUE);

        Registry.register(Registries.ITEM_GROUP, new Identifier(MOD_ID, "aba_void_brasileiro"),
                FabricItemGroup.builder()
                        .displayName(Text.literal("Void Brasileiro"))
                        .icon(() -> new ItemStack(BLOCO_CORROMPIDO))
                        .entries((context, entries) -> {
                            entries.add(BLOCO_CORROMPIDO);
                            entries.add(QUINDIM);
                            entries.add(COCADA);
                            entries.add(BRIGADEIRO_COLHER);
                            entries.add(PE_DE_MOLEQUE);
                        }).build());
    }
}
