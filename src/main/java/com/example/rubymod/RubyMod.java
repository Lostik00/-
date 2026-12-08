package com.example.rubymod;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(RubyMod.ID)
public class RubyMod {
    public static final String ID = "rubymod";
    static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ID);
    static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, ID);
    static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ID);

    // Материалы
    public static final RegistryObject<Item> RUBY = ITEMS.register("ruby", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Block> RUBY_ORE = BLOCKS.register("ruby_ore", () -> new DropExperienceBlock(
            BlockBehaviour.Properties.copy(Blocks.IRON_ORE), UniformInt.of(3, 7)));
    public static final RegistryObject<Block> RUBY_BLOCK = BLOCKS.register("ruby_block", () -> new Block(
            BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));

    static final Tier TIER = new ForgeTier(3, 900, 7.0F, 2.5F, 18,
            BlockTags.NEEDS_DIAMOND_TOOL, () -> Ingredient.of(RUBY.get()));

    static {
        ITEMS.register("ruby_ore", () -> new BlockItem(RUBY_ORE.get(), new Item.Properties()));
        ITEMS.register("ruby_block", () -> new BlockItem(RUBY_BLOCK.get(), new Item.Properties()));

        // Оружие
        ITEMS.register("ruby_sword", () -> new SwordItem(TIER, 4, -2.4F, new Item.Properties()));
        ITEMS.register("ruby_dagger", () -> new SwordItem(TIER, 1, -1.4F, new Item.Properties()));
        ITEMS.register("ruby_battle_axe", () -> new AxeItem(TIER, 7.0F, -3.2F, new Item.Properties()));

        // Еда
        food("ruby_apple", new FoodProperties.Builder().nutrition(6).saturationMod(1.0F).alwaysEat()
                .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 1), 1.0F));
        food("meat_pie", new FoodProperties.Builder().nutrition(12).saturationMod(0.8F).meat());
        food("honey_bread", new FoodProperties.Builder().nutrition(7).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0), 1.0F));
    }

    static void food(String name, FoodProperties.Builder f) {
        ITEMS.register(name, () -> new Item(new Item.Properties().food(f.build())));
    }

    static {
        TABS.register("main", () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.rubymod"))
                .icon(() -> new ItemStack(RUBY.get()))
                .displayItems((params, out) -> ITEMS.getEntries().forEach(i -> out.accept(i.get())))
                .build());
    }

    public RubyMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        BLOCKS.register(bus);
        ITEMS.register(bus);
        TABS.register(bus);
    }
}
