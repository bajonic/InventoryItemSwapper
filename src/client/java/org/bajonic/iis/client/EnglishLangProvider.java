package org.bajonic.iis.client;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class EnglishLangProvider extends FabricLanguageProvider {
    public EnglishLangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup)
    {
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider holderLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("key.iss.inv1x1", "Inventory Row 1 Item 1 Swap");
        translationBuilder.add("key.iss.inv1x2", "Inventory Row 1 Item 2 Swap");
        translationBuilder.add("key.iss.inv1x3", "Inventory Row 1 Item 3 Swap");
        translationBuilder.add("key.iss.inv1x4", "Inventory Row 1 Item 4 Swap");
        translationBuilder.add("key.iss.inv1x5", "Inventory Row 1 Item 5 Swap");
        translationBuilder.add("key.iss.inv1x6", "Inventory Row 1 Item 6 Swap");
        translationBuilder.add("key.iss.inv1x7", "Inventory Row 1 Item 7 Swap");
        translationBuilder.add("key.iss.inv1x8", "Inventory Row 1 Item 8 Swap");
        translationBuilder.add("key.iss.inv1x9", "Inventory Row 1 Item 9 Swap");

        translationBuilder.add("key.iss.inv2x1", "Inventory Row 2 Item 1 Swap");
        translationBuilder.add("key.iss.inv2x2", "Inventory Row 2 Item 2 Swap");
        translationBuilder.add("key.iss.inv2x3", "Inventory Row 2 Item 3 Swap");
        translationBuilder.add("key.iss.inv2x4", "Inventory Row 2 Item 4 Swap");
        translationBuilder.add("key.iss.inv2x5", "Inventory Row 2 Item 5 Swap");
        translationBuilder.add("key.iss.inv2x6", "Inventory Row 2 Item 6 Swap");
        translationBuilder.add("key.iss.inv2x7", "Inventory Row 2 Item 7 Swap");
        translationBuilder.add("key.iss.inv2x8", "Inventory Row 2 Item 8 Swap");
        translationBuilder.add("key.iss.inv2x9", "Inventory Row 2 Item 9 Swap");

        translationBuilder.add("key.iss.inv3x1", "Inventory Row 3 Item 1 Swap");
        translationBuilder.add("key.iss.inv3x2", "Inventory Row 3 Item 2 Swap");
        translationBuilder.add("key.iss.inv3x3", "Inventory Row 3 Item 3 Swap");
        translationBuilder.add("key.iss.inv3x4", "Inventory Row 3 Item 4 Swap");
        translationBuilder.add("key.iss.inv3x5", "Inventory Row 3 Item 5 Swap");
        translationBuilder.add("key.iss.inv3x6", "Inventory Row 3 Item 6 Swap");
        translationBuilder.add("key.iss.inv3x7", "Inventory Row 3 Item 7 Swap");
        translationBuilder.add("key.iss.inv3x8", "Inventory Row 3 Item 8 Swap");
        translationBuilder.add("key.iss.inv3x9", "Inventory Row 3 Item 9 Swap");

        translationBuilder.add("key.iss.inv4x1", "Hotbar Item 1 Swap");
        translationBuilder.add("key.iss.inv4x2", "Hotbar Item 2 Swap");
        translationBuilder.add("key.iss.inv4x3", "Hotbar Item 3 Swap");
        translationBuilder.add("key.iss.inv4x4", "Hotbar Item 4 Swap");
        translationBuilder.add("key.iss.inv4x5", "Hotbar Item 5 Swap");
        translationBuilder.add("key.iss.inv4x6", "Hotbar Item 6 Swap");
        translationBuilder.add("key.iss.inv4x7", "Hotbar Item 7 Swap");
        translationBuilder.add("key.iss.inv4x8", "Hotbar Item 8 Swap");
        translationBuilder.add("key.iss.inv4x9", "Hotbar Item 9 Swap");

        translationBuilder.add("key.category.inventory_item_swapper.inventory", "Inventory Item Swapper - Swap Menu");

    }
}
