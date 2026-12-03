package net.thatancient2.assessmentprototypemod;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.thatancient2.assessmentprototypemod.block.ModBlocks;
import net.thatancient2.assessmentprototypemod.entity.ModEntities;
import net.thatancient2.assessmentprototypemod.item.ModCreativeModeTabs;
import net.thatancient2.assessmentprototypemod.item.ModItems;
import net.thatancient2.assessmentprototypemod.loot.ModLootModifiers;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(AssessmentMod.MODID)
public class AssessmentMod {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "assessmentmod";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public AssessmentMod(IEventBus modEventBus, ModContainer modContainer) {

        //funny logger
        //for the sake of all Gups, Deli please don't change this or there will be an argument in logs
        LOGGER.info("There are Gups in your game file- WE ARE THE GUPLINGS PLEASE FEED US");
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        //funny creative tabs
        ModCreativeModeTabs.register(modEventBus);

        //github please let me update the project thanks
        //will you work now

        //items blocks and entities duh
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModEntities.register(modEventBus);

        ModLootModifiers.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
    if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
        event.accept(ModItems.LUNARCOIN);
        event.accept(ModItems.EGOCENTRISM);
        event.accept(ModItems.UKELELE);
        event.accept(ModItems.ATGMISSILEMKI);
        event.accept(ModItems.NOXIOUSTHORN);
        event.accept(ModItems.GESTUREOFTHEDROWNED);
        event.accept(ModItems.POLYLUTE);
        event.accept(ModItems.SHATTERINGJUSTICE);
        event.accept(ModItems.IRRADIANTPEARL);
        event.accept(ModItems.PLANULA);
        event.accept(ModItems.PLASMASHRIMP);
    }
    if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
        event.accept(ModBlocks.SIMULACRUM_GROUND);
    }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

}
