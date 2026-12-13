package com.breakinblocks.nutritional.datagen;

import com.breakinblocks.nutritional.Nutritional;
import com.breakinblocks.nutritional.data.registry.NutritionalRegistries;
import com.breakinblocks.nutritional.datagen.builtin.DefaultAdvancements;
import com.breakinblocks.nutritional.datagen.builtin.DefaultDimensionModifiers;
import com.breakinblocks.nutritional.datagen.builtin.DefaultEffects;
import com.breakinblocks.nutritional.datagen.builtin.DefaultFoodHints;
import com.breakinblocks.nutritional.datagen.builtin.DefaultNutrientScales;
import com.breakinblocks.nutritional.datagen.builtin.DefaultNutrients;
import com.breakinblocks.nutritional.datagen.builtin.DefaultRewards;
import com.breakinblocks.nutritional.datagen.builtin.DefaultTiers;
import com.breakinblocks.nutritional.datagen.lang.EnUsLangProvider;
import com.breakinblocks.nutritional.datagen.tags.NutritionalItemTagsProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = Nutritional.MOD_ID)
public final class NutritionalDataGenerators {

    private NutritionalDataGenerators() {}

    @SubscribeEvent
    public static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.add(NutritionalRegistries.NUTRIENT, DefaultNutrients::bootstrap)
                .add(NutritionalRegistries.EFFECT, DefaultEffects::bootstrap)
                .add(NutritionalRegistries.FOOD_HINT, DefaultFoodHints::bootstrap)
                .add(NutritionalRegistries.DIET_TIER, DefaultTiers::bootstrap)
                .add(NutritionalRegistries.SUSTAINED_REWARD, DefaultRewards::bootstrap)
                .add(NutritionalRegistries.DIMENSION_MODIFIER, DefaultDimensionModifiers::bootstrap)
                .advancement(DefaultAdvancements::new);
    }

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent.Client event) {
        event.createProvider(NutritionalItemTagsProvider::new);
        event.createProvider(DefaultNutrientScales::new);
        event.createProvider(EnUsLangProvider::new);
    }
}
