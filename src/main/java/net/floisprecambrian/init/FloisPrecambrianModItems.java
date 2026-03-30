/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.floisprecambrian.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.floisprecambrian.item.ZirconitemItem;
import net.floisprecambrian.item.ProterozoicItem;
import net.floisprecambrian.item.HadeanItem;
import net.floisprecambrian.item.ArcheanItem;
import net.floisprecambrian.FloisPrecambrianMod;

public class FloisPrecambrianModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(FloisPrecambrianMod.MODID);
	public static final DeferredItem<Item> HADEAN;
	public static final DeferredItem<Item> BLACKSAND;
	public static final DeferredItem<Item> LAVACOBBLESTONE;
	public static final DeferredItem<Item> LAVAROCK;
	public static final DeferredItem<Item> MOLTEN_LAVACOBBLESTONE;
	public static final DeferredItem<Item> HADEANPORTALBLOCK;
	public static final DeferredItem<Item> METEORITICIRON;
	public static final DeferredItem<Item> ZIRCONORE;
	public static final DeferredItem<Item> ZIRCONITEM;
	public static final DeferredItem<Item> ZIRCONBLOCK;
	public static final DeferredItem<Item> LIGHT_ASH;
	public static final DeferredItem<Item> ASH;
	public static final DeferredItem<Item> DARK_ASH;
	public static final DeferredItem<Item> ARCHEANPORTALBLOCK;
	public static final DeferredItem<Item> ARCHEAN;
	public static final DeferredItem<Item> RIPPLEDBLACKSAND;
	public static final DeferredItem<Item> ARCHEAN_MICROBIALMAT;
	public static final DeferredItem<Item> PROTEROZOICPORTALBLOCK;
	public static final DeferredItem<Item> PROTEROZOIC;
	public static final DeferredItem<Item> IRONSAND;
	public static final DeferredItem<Item> RIPPLEDIRONSAND;
	public static final DeferredItem<Item> MICROBIALMATT;
	public static final DeferredItem<Item> TAWUIA;
	public static final DeferredItem<Item> ANCIENTMUD;
	public static final DeferredItem<Item> GRYPANIA;
	public static final DeferredItem<Item> REDALGAE;
	public static final DeferredItem<Item> GREENALGAE;
	public static final DeferredItem<Item> STROMATOLITESTEM;
	public static final DeferredItem<Item> STROMATOLITE;
	public static final DeferredItem<Item> IRONSTONE;
	public static final DeferredItem<Item> HORODYSKIA;
	public static final DeferredItem<Item> BACTERIALMAT;
	public static final DeferredItem<Item> BOMAKELLIA;
	public static final DeferredItem<Item> FUNISIA;
	public static final DeferredItem<Item> HELICOLOCELLUS;
	public static final DeferredItem<Item> BELTANELLIFORMIS;
	public static final DeferredItem<Item> SCORIA;
	public static final DeferredItem<Item> ARBOREA;
	public static final DeferredItem<Item> RANGEA;
	public static final DeferredItem<Item> CHARNIA;
	public static final DeferredItem<Item> PARACHARNIA;
	public static final DeferredItem<Item> SWARTPUNTIA;
	public static final DeferredItem<Item> FINKOELLA;
	public static final DeferredItem<Item> CLOUDINA;
	public static final DeferredItem<Item> AKROPHYLLAS;
	public static final DeferredItem<Item> AUSIA;
	public static final DeferredItem<Item> AURORALUMINA;
	static {
		HADEAN = REGISTRY.register("hadean", HadeanItem::new);
		BLACKSAND = block(FloisPrecambrianModBlocks.BLACKSAND);
		LAVACOBBLESTONE = block(FloisPrecambrianModBlocks.LAVACOBBLESTONE);
		LAVAROCK = block(FloisPrecambrianModBlocks.LAVAROCK);
		MOLTEN_LAVACOBBLESTONE = block(FloisPrecambrianModBlocks.MOLTEN_LAVACOBBLESTONE);
		HADEANPORTALBLOCK = block(FloisPrecambrianModBlocks.HADEANPORTALBLOCK);
		METEORITICIRON = block(FloisPrecambrianModBlocks.METEORITICIRON);
		ZIRCONORE = block(FloisPrecambrianModBlocks.ZIRCONORE);
		ZIRCONITEM = REGISTRY.register("zirconitem", ZirconitemItem::new);
		ZIRCONBLOCK = block(FloisPrecambrianModBlocks.ZIRCONBLOCK);
		LIGHT_ASH = block(FloisPrecambrianModBlocks.LIGHT_ASH);
		ASH = block(FloisPrecambrianModBlocks.ASH);
		DARK_ASH = block(FloisPrecambrianModBlocks.DARK_ASH);
		ARCHEANPORTALBLOCK = block(FloisPrecambrianModBlocks.ARCHEANPORTALBLOCK);
		ARCHEAN = REGISTRY.register("archean", ArcheanItem::new);
		RIPPLEDBLACKSAND = block(FloisPrecambrianModBlocks.RIPPLEDBLACKSAND);
		ARCHEAN_MICROBIALMAT = block(FloisPrecambrianModBlocks.ARCHEAN_MICROBIALMAT);
		PROTEROZOICPORTALBLOCK = block(FloisPrecambrianModBlocks.PROTEROZOICPORTALBLOCK);
		PROTEROZOIC = REGISTRY.register("proterozoic", ProterozoicItem::new);
		IRONSAND = block(FloisPrecambrianModBlocks.IRONSAND);
		RIPPLEDIRONSAND = block(FloisPrecambrianModBlocks.RIPPLEDIRONSAND);
		MICROBIALMATT = block(FloisPrecambrianModBlocks.MICROBIALMATT);
		TAWUIA = block(FloisPrecambrianModBlocks.TAWUIA);
		ANCIENTMUD = block(FloisPrecambrianModBlocks.ANCIENTMUD);
		GRYPANIA = block(FloisPrecambrianModBlocks.GRYPANIA);
		REDALGAE = block(FloisPrecambrianModBlocks.REDALGAE);
		GREENALGAE = block(FloisPrecambrianModBlocks.GREENALGAE);
		STROMATOLITESTEM = block(FloisPrecambrianModBlocks.STROMATOLITESTEM);
		STROMATOLITE = block(FloisPrecambrianModBlocks.STROMATOLITE);
		IRONSTONE = block(FloisPrecambrianModBlocks.IRONSTONE);
		HORODYSKIA = block(FloisPrecambrianModBlocks.HORODYSKIA);
		BACTERIALMAT = block(FloisPrecambrianModBlocks.BACTERIALMAT);
		BOMAKELLIA = block(FloisPrecambrianModBlocks.BOMAKELLIA);
		FUNISIA = block(FloisPrecambrianModBlocks.FUNISIA);
		HELICOLOCELLUS = block(FloisPrecambrianModBlocks.HELICOLOCELLUS);
		BELTANELLIFORMIS = block(FloisPrecambrianModBlocks.BELTANELLIFORMIS);
		SCORIA = block(FloisPrecambrianModBlocks.SCORIA);
		ARBOREA = block(FloisPrecambrianModBlocks.ARBOREA);
		RANGEA = block(FloisPrecambrianModBlocks.RANGEA);
		CHARNIA = block(FloisPrecambrianModBlocks.CHARNIA);
		PARACHARNIA = block(FloisPrecambrianModBlocks.PARACHARNIA);
		SWARTPUNTIA = block(FloisPrecambrianModBlocks.SWARTPUNTIA);
		FINKOELLA = block(FloisPrecambrianModBlocks.FINKOELLA);
		CLOUDINA = block(FloisPrecambrianModBlocks.CLOUDINA);
		AKROPHYLLAS = block(FloisPrecambrianModBlocks.AKROPHYLLAS);
		AUSIA = block(FloisPrecambrianModBlocks.AUSIA);
		AURORALUMINA = block(FloisPrecambrianModBlocks.AURORALUMINA);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}