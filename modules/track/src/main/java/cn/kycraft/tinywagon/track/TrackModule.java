package cn.kycraft.tinywagon.track;

import cn.kycraft.lattice.registration.RegistryGroup;
import cn.kycraft.tinywagon.TinyWagon;
import cn.kycraft.tinywagon.registeries.TinyWagonRegistry;
import io.micronaut.context.annotation.Context;
import jakarta.annotation.PostConstruct;

/**
 * Track module bootstrap. Its registries are attached to the shared {@link TinyWagonRegistry#COMMON}
 * tree so that {@code TinyWagon} registers them together with the core content.
 */
@Context
public class TrackModule {

    public static final RegistryGroup REGISTRY_GROUP = new RegistryGroup()
            .setParent(TinyWagonRegistry.COMMON);

    @PostConstruct
    public void init() {
        TinyWagon.LOGGER.info("Track module initialized.");
    }
}
