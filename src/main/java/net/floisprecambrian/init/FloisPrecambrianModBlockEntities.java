/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.floisprecambrian.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.items.wrapper.SidedInvWrapper;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.floisprecambrian.block.entity.AusiaBlockEntity;
import net.floisprecambrian.block.entity.AuroraluminaBlockEntity;
import net.floisprecambrian.block.entity.AkrophyllasBlockEntity;
import net.floisprecambrian.FloisPrecambrianMod;

@EventBusSubscriber
public class FloisPrecambrianModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, FloisPrecambrianMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AkrophyllasBlockEntity>> AKROPHYLLAS = register("akrophyllas", FloisPrecambrianModBlocks.AKROPHYLLAS, AkrophyllasBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AusiaBlockEntity>> AUSIA = register("ausia", FloisPrecambrianModBlocks.AUSIA, AusiaBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AuroraluminaBlockEntity>> AURORALUMINA = register("auroralumina", FloisPrecambrianModBlocks.AURORALUMINA, AuroraluminaBlockEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, AKROPHYLLAS.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, AUSIA.get(), SidedInvWrapper::new);
		event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, AURORALUMINA.get(), SidedInvWrapper::new);
	}
}