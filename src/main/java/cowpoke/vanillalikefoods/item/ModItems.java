package cowpoke.vanillalikefoods.item;

import cowpoke.vanillalikefoods.VanillaLikeFoods;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;
import net.minecraft.world.food.FoodProperties;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public final class ModItems {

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

    public static final Item CARROT_SOUP = register("carrot_soup", Item::new, new Item.Properties().food(
            new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationModifier(7.2f)
                    .build()

    )
            .component(DataComponents.MAX_STACK_SIZE,1)
            .usingConvertsTo(Items.BOWL));

    public static final Item PUMPKIN_SOUP = register("pumpkin_soup", Item::new, new Item.Properties().food(
            new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationModifier(7.2f)
                    .build()

    )
            .component(DataComponents.MAX_STACK_SIZE,1)
            .usingConvertsTo(Items.BOWL));

    public static final Item KELP_SOUP = register("kelp_soup", Item::new, new Item.Properties().food(
            new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationModifier(7.2f)
                    .build()

    )
            .component(DataComponents.MAX_STACK_SIZE,1)
            .usingConvertsTo(Items.BOWL));

    //todo make chocolate milk clear status effects
    public static final Item CHOCOLATE_MILK = register("chocolate_milk", Item::new, new Item.Properties().food(
            new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationModifier(3.0f)
                    .alwaysEdible()
                    .build(),

            new Consumable(
                    1,
                    ItemUseAnimation.DRINK,
                    Optional.of(SoundEvents.GENERIC_DRINK),
                    false,
                    List.of(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 20*10, 0), 1.0f)))
            ).component(
            DataComponents.MAX_STACK_SIZE,1).usingConvertsTo(Items.BUCKET).craftRemainder(Items.BUCKET)
    );


    //register method for adding items
    public static <MyItem extends Item> MyItem register(String name, Function<Item.Properties, MyItem> itemFactory, Item.Properties settings) {

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, VanillaLikeFoods.id(name));
        MyItem item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static void init() {

        //add items to creative menu

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(output -> output.insertAfter(Items.PUMPKIN_PIE, SWEET_BERRY_PIE));

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(output -> output.insertAfter(Items.PUMPKIN_PIE, APPLE_PIE));

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(output -> output.insertAfter(Items.MILK_BUCKET, CHOCOLATE_MILK));

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(output -> output.insertAfter(Items.BEETROOT_SOUP, KELP_SOUP));

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(output -> output.insertAfter(Items.BEETROOT_SOUP, PUMPKIN_SOUP));

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(output -> output.insertAfter(Items.BEETROOT_SOUP, CARROT_SOUP));

    }
}