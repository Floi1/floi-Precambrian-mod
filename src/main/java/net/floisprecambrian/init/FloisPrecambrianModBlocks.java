/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.floisprecambrian.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.floisprecambrian.block.*;
import net.floisprecambrian.FloisPrecambrianMod;

public class FloisPrecambrianModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(FloisPrecambrianMod.MODID);
	public static final DeferredBlock<Block> HADEAN_PORTAL;
	public static final DeferredBlock<Block> BLACKSAND;
	public static final DeferredBlock<Block> LAVACOBBLESTONE;
	public static final DeferredBlock<Block> LAVAROCK;
	public static final DeferredBlock<Block> MOLTEN_LAVACOBBLESTONE;
	public static final DeferredBlock<Block> HADEANPORTALBLOCK;
	public static final DeferredBlock<Block> METEORITICIRON;
	public static final DeferredBlock<Block> ZIRCONORE;
	public static final DeferredBlock<Block> ZIRCONBLOCK;
	public static final DeferredBlock<Block> LIGHT_ASH;
	public static final DeferredBlock<Block> ASH;
	public static final DeferredBlock<Block> DARK_ASH;
	public static final DeferredBlock<Block> ARCHEANPORTALBLOCK;
	public static final DeferredBlock<Block> ARCHEAN_PORTAL;
	public static final DeferredBlock<Block> RIPPLEDBLACKSAND;
	public static final DeferredBlock<Block> ARCHEAN_MICROBIALMAT;
	public static final DeferredBlock<Block> PROTEROZOICPORTALBLOCK;
	public static final DeferredBlock<Block> PROTEROZOIC_PORTAL;
	public static final DeferredBlock<Block> IRONSAND;
	public static final DeferredBlock<Block> RIPPLEDIRONSAND;
	public static final DeferredBlock<Block> MICROBIALMATT;
	public static final DeferredBlock<Block> TAWUIA;
	public static final DeferredBlock<Block> ANCIENTMUD;
	public static final DeferredBlock<Block> GRYPANIA;
	public static final DeferredBlock<Block> REDALGAE;
	public static final DeferredBlock<Block> GREENALGAE;
	public static final DeferredBlock<Block> STROMATOLITESTEM;
	public static final DeferredBlock<Block> STROMATOLITE;
	public static final DeferredBlock<Block> IRONSTONE;
	public static final DeferredBlock<Block> HORODYSKIA;
	public static final DeferredBlock<Block> BACTERIALMAT;
	public static final DeferredBlock<Block> BOMAKELLIA;
	public static final DeferredBlock<Block> FUNISIA;
	public static final DeferredBlock<Block> HELICOLOCELLUS;
	public static final DeferredBlock<Block> BELTANELLIFORMIS;
	public static final DeferredBlock<Block> SCORIA;
	public static final DeferredBlock<Block> ARBOREA;
	public static final DeferredBlock<Block> RANGEA;
	public static final DeferredBlock<Block> CHARNIA;
	public static final DeferredBlock<Block> PARACHARNIA;
	public static final DeferredBlock<Block> SWARTPUNTIA;
	public static final DeferredBlock<Block> FINKOELLA;
	public static final DeferredBlock<Block> CLOUDINA;
	public static final DeferredBlock<Block> AKROPHYLLAS;
	public static final DeferredBlock<Block> AUSIA;
	public static final DeferredBlock<Block> AURORALUMINA;
	static {
		HADEAN_PORTAL = REGISTRY.register("hadean_portal", HadeanPortalBlock::new);
		BLACKSAND = REGISTRY.register("blacksand", BlacksandBlock::new);
		LAVACOBBLESTONE = REGISTRY.register("lavacobblestone", BlackcobblestoneBlock::new);
		LAVAROCK = REGISTRY.register("lavarock", LavarockBlock::new);
		MOLTEN_LAVACOBBLESTONE = REGISTRY.register("molten_lavacobblestone", MoltenLavacobblestoneBlock::new);
		HADEANPORTALBLOCK = REGISTRY.register("hadeanportalblock", HadeanportalblockBlock::new);
		METEORITICIRON = REGISTRY.register("meteoriticiron", MeteoriticironBlock::new);
		ZIRCONORE = REGISTRY.register("zirconore", ZirconoreBlock::new);
		ZIRCONBLOCK = REGISTRY.register("zirconblock", ZirconblockBlock::new);
		LIGHT_ASH = REGISTRY.register("light_ash", LightashBlock::new);
		ASH = REGISTRY.register("ash", AshBlock::new);
		DARK_ASH = REGISTRY.register("dark_ash", DarkashBlock::new);
		ARCHEANPORTALBLOCK = REGISTRY.register("archeanportalblock", ArcheanportalblockBlock::new);
		ARCHEAN_PORTAL = REGISTRY.register("archean_portal", ArcheanPortalBlock::new);
		RIPPLEDBLACKSAND = REGISTRY.register("rippledblacksand", RippledblacksandBlock::new);
		ARCHEAN_MICROBIALMAT = REGISTRY.register("archean_microbialmat", MicrobialmatBlock::new);
		PROTEROZOICPORTALBLOCK = REGISTRY.register("proterozoicportalblock", ProterozoicportalblockBlock::new);
		PROTEROZOIC_PORTAL = REGISTRY.register("proterozoic_portal", ProterozoicPortalBlock::new);
		IRONSAND = REGISTRY.register("ironsand", IronsandBlock::new);
		RIPPLEDIRONSAND = REGISTRY.register("rippledironsand", RippledironsandBlock::new);
		MICROBIALMATT = REGISTRY.register("microbialmatt", MicrobialmattBlock::new);
		TAWUIA = REGISTRY.register("tawuia", TawuiaBlock::new);
		ANCIENTMUD = REGISTRY.register("ancientmud", AncientmudBlock::new);
		GRYPANIA = REGISTRY.register("grypania", GrypaniaBlock::new);
		REDALGAE = REGISTRY.register("redalgae", RedalgaeBlock::new);
		GREENALGAE = REGISTRY.register("greenalgae", GreenalgaeBlock::new);
		STROMATOLITESTEM = REGISTRY.register("stromatolitestem", StromatolitestemBlock::new);
		STROMATOLITE = REGISTRY.register("stromatolite", StromatoliteBlock::new);
		IRONSTONE = REGISTRY.register("ironstone", IronstoneBlock::new);
		HORODYSKIA = REGISTRY.register("horodyskia", HorodyskiaBlock::new);
		BACTERIALMAT = REGISTRY.register("bacterialmat", BacterialmatBlock::new);
		BOMAKELLIA = REGISTRY.register("bomakellia", BomakelliaBlock::new);
		FUNISIA = REGISTRY.register("funisia", FunisiaBlock::new);
		HELICOLOCELLUS = REGISTRY.register("helicolocellus", HelicolocellusBlock::new);
		BELTANELLIFORMIS = REGISTRY.register("beltanelliformis", BeltanelliformisBlock::new);
		SCORIA = REGISTRY.register("scoria", ScoriaBlock::new);
		ARBOREA = REGISTRY.register("arborea", ArboreaBlock::new);
		RANGEA = REGISTRY.register("rangea", RangeaBlock::new);
		CHARNIA = REGISTRY.register("charnia", CharniaBlock::new);
		PARACHARNIA = REGISTRY.register("paracharnia", ParacharniaBlock::new);
		SWARTPUNTIA = REGISTRY.register("swartpuntia", SwartpuntiaBlock::new);
		FINKOELLA = REGISTRY.register("finkoella", FinkoellaBlock::new);
		CLOUDINA = REGISTRY.register("cloudina", CloudinaBlock::new);
		AKROPHYLLAS = REGISTRY.register("akrophyllas", AkrophyllasBlock::new);
		AUSIA = REGISTRY.register("ausia", AusiaBlock::new);
		AURORALUMINA = REGISTRY.register("auroralumina", AuroraluminaBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}