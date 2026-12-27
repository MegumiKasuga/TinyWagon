package cn.kycraft.tinywagon.tabs;

import cn.kycraft.lattice.registration.minecraft.creative_tab.CreativeTabReg;
import cn.kycraft.tinywagon.block.RailBufferStopBlocks;
import cn.kycraft.tinywagon.item.BufferStopItems;
import cn.kycraft.tinywagon.registeries.TinyWagonRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class TWTabs {
    public static final CreativeTabReg TW_TAB = new CreativeTabReg("tiny_wagon_tab")
            .title(Component.translatable("itemGroup.tiny_wagon_tab"))
            .icon(() -> new ItemStack(RailBufferStopBlocks.RAIL_BUFFER_STOP_BLOCK_REG.getEntry()))
            .displayItems((params, output) -> output.accept(BufferStopItems.BUFFER_STOP_ITEMS.getEntry()))
            .setParent(TinyWagonRegistry.COMMON);

    public static void bootstrap(){}

    private TWTabs(){}
}
