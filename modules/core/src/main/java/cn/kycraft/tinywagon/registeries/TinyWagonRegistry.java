package cn.kycraft.tinywagon.registeries;

import cn.kycraft.lattice.LatticeRegistry;
import cn.kycraft.lattice.registration.Registry;
import cn.kycraft.tinywagon.TinyWagon;

public class TinyWagonRegistry {
    /**
     * TinyWagon 唯一的注册根。方块/物品等注册项通过 {@code setParent} 挂载，
     * 由 {@link Registry#register(net.neoforged.bus.api.IEventBus)} 统一分发到注册事件，
     * 客户端侧再调用 {@link Registry#registerClient(net.neoforged.bus.api.IEventBus)}。
     */
    public static final Registry COMMON = LatticeRegistry.getRegistryOf(TinyWagon.MODID);

    private TinyWagonRegistry(){}
}
