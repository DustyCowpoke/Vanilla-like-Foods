package cowpoke.vanillalikefoods.item;

import java.util.function.Function;

import cowpoke.vanillalikefoods.VanillaLikeFoods;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public final class ModBlocks {

    public static final CakeBlock CHOCOLATE_CAKE = register("chocolate_cake", CakeBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(0.5f, 0.5f)
                    .sound(BlockSoundSets.WOOL),
            1
    );

//    private static Block register1(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
//        var blockKey = ResourceKey.create(Registries.BLOCK, VanillaLikeFoods.id(name));
//        Block block = factory.apply(properties.setId(blockKey));
//        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
//
//        var itemKey = ResourceKey.create(Registries.ITEM, VanillaLikeFoods.id(name));
//        var props = new Item.Properties().setId(itemKey).useBlockDescriptionPrefix();
//        Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, props));
//        return block;
//    }

    public static <MyBlock extends Block> MyBlock register(String name, Function<BlockBehaviour.Properties, MyBlock> factory,
                                                            BlockBehaviour.Properties settings, int stackSize) {

        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, VanillaLikeFoods.id(name));
        MyBlock block = factory.apply(settings.setId(blockKey));
        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        var itemKey = ResourceKey.create(Registries.ITEM, VanillaLikeFoods.id(name));
        var props = new Item.Properties().setId(itemKey).useBlockDescriptionPrefix().component(DataComponents.MAX_STACK_SIZE, stackSize);
        Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, props));

        return block;
    }
//    public static <MyBlock extends Block> MyBlock register2(String name, Function<BlockBehaviour.Properties, MyBlock> factory,
//                                                           Function<Item.Properties, Item> itemFactory,
//                                                           BlockBehaviour.Properties bSettings, Item.Properties iSettings) {
//
//        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, VanillaLikeFoods.id(name));
//        MyBlock block = factory.apply(bSettings.setId(blockKey));
//        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
//
//        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, VanillaLikeFoods.id(name));
//        Item item = itemFactory.apply(iSettings.setId(itemKey));
//        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
//
//        return block;
//    }
//

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(output -> output.insertAfter(Items.CAKE, CHOCOLATE_CAKE));

    }
}
