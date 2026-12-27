package cn.kycraft.tinywagon.item;

import cn.kycraft.lattice.registration.minecraft.item.ItemReg;
import cn.kycraft.tinywagon.registeries.TinyWagonRegistry;

public class BufferStopItems {
    public static final ItemReg<BufferStopItem> BUFFER_STOP_ITEMS =
            ItemReg.of("buffer_stop", BufferStopItem::new).setParent(TinyWagonRegistry.COMMON);

    public static void bootstrap(){}

    private BufferStopItems(){}
}
