package me.plaz.bountyofthesea.datagen;

import me.plaz.bountyofthesea.BountyoftheSea;
import me.plaz.bountyofthesea.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, BountyoftheSea.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.FISHING_ROD.get(), ModelTemplates.FLAT_HANDHELD_ROD_ITEM);

        // reminder: ModelProvider fails if any of the mod's items/blocks has no model
        // delete these lines when you delete the example block/item
        blockModels.createTrivialCube(BountyoftheSea.EXAMPLE_BLOCK.get());
        itemModels.generateFlatItem(BountyoftheSea.EXAMPLE_ITEM.get(), ModelTemplates.FLAT_ITEM);
    }
}
