package cowpoke.vanillalikefoods.item;

import cowpoke.vanillalikefoods.VanillaLikeFoods;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.food.FoodProperties;
import java.util.function.Function;

public final class ModItems {

//    public static final Item SWEET_BERRY_PIE = register("sweet_berry_pie");

    public static final Item SWEET_BERRY_PIE = register("sweet_berry_pie", Item::new, new Item.Properties().food(
            new FoodProperties.Builder()
                    .nutrition(7)
                    .saturationModifier(3.0f)
                    .build()

    ));

    public static final Item APPLE_PIE = register("apple_pie", Item::new, new Item.Properties().food(
            new FoodProperties.Builder()
                    .nutrition(7)
                    .saturationModifier(4.0f)
                    .build()

    ));


    public static <MyItem extends Item> MyItem register(String name, Function<Item.Properties, MyItem> itemFactory, Item.Properties settings) {

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, VanillaLikeFoods.id(name));
        MyItem item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    //old register method which only works for items
//    private static Item register(String name) {
//        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, VanillaLikeFoods.id(name));
//        Item item = new Item(new Item.Properties().setId(key));
//        return Registry.register(BuiltInRegistries.ITEM, key, item);
//    }

    public static void init() {

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(output -> output.insertAfter(Items.PUMPKIN_PIE, SWEET_BERRY_PIE));

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(output -> output.insertAfter(Items.PUMPKIN_PIE, APPLE_PIE));
    }
}