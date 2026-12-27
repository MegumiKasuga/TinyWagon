package cn.kycraft.tinywagon;

import cn.kycraft.lattice.inject.ModApplicationContext;
import cn.kycraft.tinywagon.block.RailBufferStopBlocks;
import cn.kycraft.tinywagon.item.BufferStopItems;
import cn.kycraft.tinywagon.registeries.TinyWagonRegistry;
import cn.kycraft.tinywagon.tabs.TWTabs;
import io.micronaut.context.ApplicationContext;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(TinyWagon.MODID)
public class TinyWagon {

    public static final String MODID = "tiny_wagon";

    public static final Logger LOGGER = LogUtils.getLogger();

    private static volatile ApplicationContext context;

    public static ApplicationContext getContext() {
        ApplicationContext current = context;
        if (current != null) return current;
        synchronized (TinyWagon.class) {
            if (context == null) context = ModApplicationContext.create(TinyWagon.class);
            return context;
        }
    }

    public static void setContext(ApplicationContext initialized) {
        context = initialized;
    }

    public TinyWagon(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        BufferStopItems.bootstrap();
        RailBufferStopBlocks.bootstrop();
        TWTabs.bootstrap();
        // Starts the Micronaut context so feature modules (@Context entry points such as
        // TrackModule / WagonModule) attach their registries before the common tree is registered.
        var applicationContext = ModApplicationContext.create(TinyWagon.class);
        setContext(applicationContext);
        ModApplicationContext.init(applicationContext, modEventBus, modContainer);
        TinyWagonRegistry.COMMON.register(modEventBus);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            TinyWagonRegistry.COMMON.registerClient(modEventBus);
        }
        NeoForge.EVENT_BUS.register(this);

        modContainer.registerConfig(ModConfig.Type.COMMON, TinyWagonConfig.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (TinyWagonConfig.LOG_DIRT_BLOCK.getAsBoolean()) {
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
        }

        LOGGER.info("{}{}", TinyWagonConfig.MAGIC_NUMBER_INTRODUCTION.get(), TinyWagonConfig.MAGIC_NUMBER.getAsInt());

        TinyWagonConfig.ITEM_STRINGS.get().forEach((item) -> LOGGER.info("ITEM >> {}", item));
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("");
    }
}
