package me.plaz.bountyofthesea.item;

import me.plaz.bountyofthesea.BountyoftheSea;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(BountyoftheSea.MODID);

    public static final DeferredItem<ResourceRodItem> FISHING_ROD =
            ITEMS.registerItem("resource_rod", ResourceRodItem::new,
                    p -> p.stacksTo(1).durability(256));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);

    }
}
