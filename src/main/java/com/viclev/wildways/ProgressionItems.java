package com.viclev.wildways;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.component.DamageResistant;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

import java.util.List;
import java.util.function.Function;

public final class ProgressionItems {
	public static final Item QUARTZ_SWORD = sword("quartz_sword", ProgressionMaterials.QUARTZ_TOOL, ProgressionMaterials.SWORD_ATTACK_DAMAGE, ProgressionMaterials.SWORD_ATTACK_SPEED);
	public static final Item QUARTZ_SPEAR = register("quartz_spear", Item::new, ProgressionSpears.quartzProperties());
	public static final Item QUARTZ_PICKAXE = pickaxe("quartz_pickaxe", ProgressionMaterials.QUARTZ_TOOL);
	public static final Item QUARTZ_AXE = axe("quartz_axe", ProgressionMaterials.QUARTZ_TOOL, ProgressionMaterials.AXE_ATTACK_DAMAGE, ProgressionMaterials.AXE_ATTACK_SPEED);
	public static final Item QUARTZ_SHOVEL = shovel("quartz_shovel", ProgressionMaterials.QUARTZ_TOOL, ProgressionMaterials.SHOVEL_ATTACK_DAMAGE, ProgressionMaterials.SHOVEL_ATTACK_SPEED);
	public static final Item QUARTZ_HOE = hoe("quartz_hoe", ProgressionMaterials.QUARTZ_TOOL, ProgressionMaterials.HOE_ATTACK_SPEED);
	public static final Item QUARTZ_HELMET = armor("quartz_helmet", ProgressionMaterials.QUARTZ_ARMOR, ArmorType.HELMET, false, false);
	public static final Item QUARTZ_CHESTPLATE = armor("quartz_chestplate", ProgressionMaterials.QUARTZ_ARMOR, ArmorType.CHESTPLATE, false, false);
	public static final Item QUARTZ_LEGGINGS = armor("quartz_leggings", ProgressionMaterials.QUARTZ_ARMOR, ArmorType.LEGGINGS, false, false);
	public static final Item QUARTZ_BOOTS = armor("quartz_boots", ProgressionMaterials.QUARTZ_ARMOR, ArmorType.BOOTS, false, false);

	public static final Item AMETHYST_SWORD = sword("amethyst_sword", ProgressionMaterials.AMETHYST_TOOL, ProgressionMaterials.SWORD_ATTACK_DAMAGE, ProgressionMaterials.SWORD_ATTACK_SPEED + ProgressionMaterials.AMETHYST_ATTACK_SPEED_BONUS);
	public static final Item AMETHYST_SPEAR = register("amethyst_spear", Item::new, ProgressionSpears.amethystProperties());
	public static final Item AMETHYST_PICKAXE = pickaxe("amethyst_pickaxe", ProgressionMaterials.AMETHYST_TOOL, ProgressionMaterials.PICKAXE_ATTACK_SPEED + ProgressionMaterials.AMETHYST_ATTACK_SPEED_BONUS);
	public static final Item AMETHYST_AXE = axe("amethyst_axe", ProgressionMaterials.AMETHYST_TOOL, ProgressionMaterials.AXE_ATTACK_DAMAGE, ProgressionMaterials.AXE_ATTACK_SPEED + ProgressionMaterials.AMETHYST_ATTACK_SPEED_BONUS);
	public static final Item AMETHYST_SHOVEL = shovel("amethyst_shovel", ProgressionMaterials.AMETHYST_TOOL, ProgressionMaterials.SHOVEL_ATTACK_DAMAGE, ProgressionMaterials.SHOVEL_ATTACK_SPEED + ProgressionMaterials.AMETHYST_ATTACK_SPEED_BONUS);
	public static final Item AMETHYST_HOE = hoe("amethyst_hoe", ProgressionMaterials.AMETHYST_TOOL, ProgressionMaterials.HOE_ATTACK_SPEED + ProgressionMaterials.AMETHYST_ATTACK_SPEED_BONUS);
	public static final Item AMETHYST_HELMET = armor("amethyst_helmet", ProgressionMaterials.AMETHYST_ARMOR, ArmorType.HELMET, true, false);
	public static final Item AMETHYST_CHESTPLATE = armor("amethyst_chestplate", ProgressionMaterials.AMETHYST_ARMOR, ArmorType.CHESTPLATE, true, false);
	public static final Item AMETHYST_LEGGINGS = armor("amethyst_leggings", ProgressionMaterials.AMETHYST_ARMOR, ArmorType.LEGGINGS, true, false);
	public static final Item AMETHYST_BOOTS = armor("amethyst_boots", ProgressionMaterials.AMETHYST_ARMOR, ArmorType.BOOTS, true, false);

	public static final Item GOLD_SWORD = Items.GOLDEN_SWORD;
	public static final Item GOLD_PICKAXE = Items.GOLDEN_PICKAXE;
	public static final Item GOLD_AXE = Items.GOLDEN_AXE;
	public static final Item GOLD_SHOVEL = Items.GOLDEN_SHOVEL;
	public static final Item GOLD_HOE = Items.GOLDEN_HOE;
	public static final Item GOLD_HELMET = Items.GOLDEN_HELMET;
	public static final Item GOLD_CHESTPLATE = Items.GOLDEN_CHESTPLATE;
	public static final Item GOLD_LEGGINGS = Items.GOLDEN_LEGGINGS;
	public static final Item GOLD_BOOTS = Items.GOLDEN_BOOTS;

	public static final Item REFINEMENT_QUARTZ = refinement("quartz_refinement", "quartz", List.of("helmet", "chestplate", "leggings", "boots", "sword", "spear", "pickaxe", "axe", "shovel", "hoe"));
	public static final Item REFINEMENT_AMETHYST = refinement("amethyst_refinement", "amethyst", List.of("helmet", "chestplate", "leggings", "boots", "sword", "spear", "pickaxe", "axe", "shovel", "hoe"));
	public static final Item REFINEMENT_GOLD = refinement("gold_refinement", "gold", List.of("helmet", "chestplate", "leggings", "boots", "sword", "spear", "pickaxe", "axe", "shovel", "hoe"));
	public static final Item REFINEMENT_DIAMOND = refinement("diamond_refinement", "diamond", List.of("helmet", "chestplate", "leggings", "boots", "sword", "spear", "pickaxe", "axe", "shovel", "hoe"));
	public static final Item REFINEMENT_VOLCANITE = refinement("volcanite_refinement", "volcanite", List.of("helmet", "chestplate", "leggings", "boots", "sword", "spear", "pickaxe", "axe", "shovel", "hoe"));

	public static final List<Item> QUARTZ_SET = List.of(QUARTZ_HELMET, QUARTZ_CHESTPLATE, QUARTZ_LEGGINGS, QUARTZ_BOOTS);
	public static final List<Item> AMETHYST_SET = List.of(AMETHYST_HELMET, AMETHYST_CHESTPLATE, AMETHYST_LEGGINGS, AMETHYST_BOOTS);
	public static final List<Item> GOLD_SET = List.of(GOLD_HELMET, GOLD_CHESTPLATE, GOLD_LEGGINGS, GOLD_BOOTS);
	public static final List<Item> QUARTZ_TOOLS = List.of(QUARTZ_SWORD, QUARTZ_SPEAR, QUARTZ_PICKAXE, QUARTZ_AXE, QUARTZ_SHOVEL, QUARTZ_HOE);
	public static final List<Item> AMETHYST_TOOLS = List.of(AMETHYST_SWORD, AMETHYST_SPEAR, AMETHYST_PICKAXE, AMETHYST_AXE, AMETHYST_SHOVEL, AMETHYST_HOE);
	public static final List<Item> GOLD_TOOLS = List.of(GOLD_SWORD, GOLD_PICKAXE, GOLD_AXE, GOLD_SHOVEL, GOLD_HOE);
	public static final List<Item> REFINEMENTS = List.of(REFINEMENT_QUARTZ, REFINEMENT_AMETHYST, REFINEMENT_GOLD, REFINEMENT_DIAMOND, REFINEMENT_VOLCANITE);

	private ProgressionItems() {
	}

	public static void initialize() {
		DefaultItemComponentEvents.MODIFY.register(context -> context.modify(
			List.of(Items.STONE_AXE, Items.COPPER_AXE, Items.IRON_AXE), (components, item) -> {
				// The player's base damage contributes the first point of the attack.
				double modifier = item == Items.STONE_AXE ? 6.0 : item == Items.COPPER_AXE ? 6.5 : 7.0;
				var attributes = components.build().getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
				components.set(DataComponents.ATTRIBUTE_MODIFIERS, attributes.withModifierAdded(Attributes.ATTACK_DAMAGE,
					new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, modifier, AttributeModifier.Operation.ADD_VALUE),
					EquipmentSlotGroup.MAINHAND));
			}));
		CreativeInventory.initialize();
	}

	public static boolean isAmethystArmor(Item item) {
		return WildwaysFeature.AMETHYST.enabled() && AMETHYST_SET.contains(item);
	}

	public static boolean hasAmethystHeritage(ItemStack stack) {
		return WildwaysFeature.AMETHYST.enabled() && hasHeritage(stack, "wildways_amethyst_heritage");
	}

	public static boolean hasQuartzHeritage(ItemStack stack) {
		return WildwaysFeature.QUARTZ.enabled() && hasHeritage(stack, "wildways_quartz_heritage");
	}

	public static boolean hasGoldHeritage(ItemStack stack) {
		return WildwaysFeature.GOLD_REFINEMENT.enabled() && hasHeritage(stack, "wildways_gold_heritage");
	}

	public static boolean hasVolcaniteHeritage(ItemStack stack) {
		return WildwaysFeature.VOLCANITE.enabled() && hasHeritage(stack, "wildways_volcanite_heritage");
	}

	public static boolean isVolcaniteEquipment(Item item) {
		Identifier id = BuiltInRegistries.ITEM.getKey(item);
		return id.getNamespace().equals(Wildways.MOD_ID) && id.getPath().startsWith("volcanite_")
			&& (isArmorEquipment(item) || isToolEquipment(item));
	}

	public static int strengthPenalties(ItemStack stack) {
		Item item = stack.getItem();
		if (isVolcaniteEquipment(item)) {
			return hasGoldHeritage(stack) ? 0 : 1;
		}

		Identifier id = BuiltInRegistries.ITEM.getKey(item);
		if (!id.getNamespace().equals("minecraft") || !(id.getPath().startsWith("diamond_") || id.getPath().startsWith("netherite_"))
			|| !(isArmorEquipment(item) || isToolEquipment(item))) {
			return 0;
		}

		boolean fromVolcanite = hasVolcaniteHeritage(stack);
		boolean goldPathAvailable = WildwaysFeature.GOLD_REFINEMENT.enabled() && WildwaysFeature.DIAMOND_REFINEMENT.enabled();
		int penalties = fromVolcanite ? 1 : 0;
		if ((goldPathAvailable || fromVolcanite) && !hasGoldHeritage(stack)) {
			penalties++;
		}
		return penalties;
	}

	private static boolean hasHeritage(ItemStack stack, String key) {
		CustomData data = stack.get(DataComponents.CUSTOM_DATA);
		return data != null && data.copyTag().getBoolean(key).orElse(false);
	}

	public static boolean isAmethystArmor(ItemStack stack) {
		return isAmethystArmor(stack.getItem()) || hasAmethystHeritage(stack);
	}

	public static boolean isAmethystTool(Item item) {
		return WildwaysFeature.AMETHYST.enabled() && AMETHYST_TOOLS.contains(item);
	}

	public static boolean isAmethystGear(Item item) {
		return isAmethystArmor(item) || isAmethystTool(item);
	}

	public static boolean isArmorEquipment(Item item) {
		String path = BuiltInRegistries.ITEM.getKey(item).getPath();
		return path.endsWith("_helmet") || path.endsWith("_chestplate") || path.endsWith("_leggings") || path.endsWith("_boots");
	}

	public static boolean isToolEquipment(Item item) {
		String path = BuiltInRegistries.ITEM.getKey(item).getPath();
		return path.endsWith("_sword") || path.endsWith("_spear") || path.endsWith("_pickaxe") || path.endsWith("_axe") || path.endsWith("_shovel") || path.endsWith("_hoe");
	}

	public static Item.Properties volcaniteArmorProperties(ArmorType type) {
		return armorProperties(ProgressionMaterials.VOLCANITE_ARMOR, type, false, true)
			.delayedComponent(DataComponents.DAMAGE_RESISTANT, lookup ->
				new DamageResistant(lookup.lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(DamageTypeTags.IS_EXPLOSION)));
	}

	public static Item.Properties volcaniteProperties() {
		return new Item.Properties().delayedComponent(DataComponents.DAMAGE_RESISTANT, lookup ->
			new DamageResistant(lookup.lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(DamageTypeTags.IS_EXPLOSION)));
	}

	private static Item sword(String name, ToolMaterial material, float damage, float speed) {
		return register(name, Item::new, new Item.Properties().sword(material, damage, speed));
	}

	private static Item pickaxe(String name, ToolMaterial material) {
		return pickaxe(name, material, ProgressionMaterials.PICKAXE_ATTACK_SPEED);
	}

	private static Item pickaxe(String name, ToolMaterial material, float speed) {
		return register(name, Item::new, new Item.Properties().pickaxe(material, ProgressionMaterials.PICKAXE_ATTACK_DAMAGE, speed));
	}

	private static Item axe(String name, ToolMaterial material, float damage, float speed) {
		return register(name, Item::new, new Item.Properties().axe(material, damage, speed));
	}

	private static Item shovel(String name, ToolMaterial material, float damage, float speed) {
		return register(name, Item::new, new Item.Properties().shovel(material, damage, speed));
	}

	private static Item hoe(String name, ToolMaterial material, float speed) {
		return register(name, Item::new, new Item.Properties().hoe(material, -material.attackDamageBonus(), speed));
	}

	private static Item armor(String name, ArmorMaterial material, ArmorType type, boolean amethyst, boolean volcanite) {
		return register(name, Item::new, armorProperties(material, type, amethyst, volcanite));
	}

	private static Item.Properties armorProperties(ArmorMaterial material, ArmorType type, boolean amethyst, boolean volcanite) {
		Item.Properties properties = new Item.Properties().humanoidArmor(material, type);
		EquipmentSlotGroup slot = EquipmentSlotGroup.bySlot(type.getSlot());
		ItemAttributeModifiers attributes = material.createAttributes(type);
		if (amethyst) {
			attributes = attributes.withModifierAdded(Attributes.MOVEMENT_SPEED,
				new AttributeModifier(Wildways.id("amethyst_armor_speed_" + type.getName()), ProgressionMaterials.AMETHYST_SPEED_PER_PIECE, AttributeModifier.Operation.ADD_VALUE), slot);
		}
		if (volcanite) {
			attributes = attributes.withModifierAdded(Attributes.BLOCK_INTERACTION_RANGE,
				new AttributeModifier(Wildways.id("volcanite_block_range_" + type.getName()), ProgressionMaterials.VOLCANITE_ARMOR_RANGE_PER_PIECE, AttributeModifier.Operation.ADD_VALUE), slot);
		}
		return properties.attributes(attributes);
	}

	private static Item refinement(String id, String name, List<String> baseSlots) {
		List<Identifier> baseIcons = baseSlots.stream().map(slot -> Identifier.withDefaultNamespace("container/slot/" + slot)).toList();
		return register(id, properties -> new SmithingTemplateItem(
			 net.minecraft.network.chat.Component.translatable("item.wildways." + name + "_refinement.applies_to"),
			 net.minecraft.network.chat.Component.translatable("item.wildways." + name + "_refinement.ingredients"),
			 net.minecraft.network.chat.Component.translatable("item.wildways." + name + "_refinement.base_slot"),
			 net.minecraft.network.chat.Component.translatable("item.wildways.refinement.additions_slot"),
			 baseIcons,
			 List.of(),
			 properties
		), new Item.Properties().stacksTo(64));
	}

	private static Item register(String id, Function<Item.Properties, Item> factory, Item.Properties properties) {
		ResourceKey<Item> key = ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, Wildways.id(id));
		Item item = factory.apply(properties.setId(key));
		return Registry.register(BuiltInRegistries.ITEM, key, item);
	}
}
