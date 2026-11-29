package atomicstryker.multimine.client;

import atomicstryker.multimine.common.MultiMine;
import cpw.mods.fml.client.config.GuiConfig;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.common.config.Configuration;

public class MultiMineConfigGui extends GuiConfig
{
    public MultiMineConfigGui(GuiScreen parentScreen)
    {
        super(parentScreen,
                new ConfigElement(MultiMine.instance().config.getCategory(Configuration.CATEGORY_GENERAL)).getChildElements(),
                "multimine", "multimine", false, false, "MultiMine Fork for GTNH");
    }
}
