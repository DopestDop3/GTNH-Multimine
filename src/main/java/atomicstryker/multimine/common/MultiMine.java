package atomicstryker.multimine.common;

import atomicstryker.multimine.common.network.NetworkHelper;
import atomicstryker.multimine.common.network.PartialBlockPacket;
import atomicstryker.multimine.common.network.PartialBlockRemovalPacket;
import cpw.mods.fml.client.event.ConfigChangedEvent;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.Mod.Instance;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.Configuration;

/**
 * FML superclass causing all of the things to happen. Registers everything, causes the Mod parts
 * to load, keeps the common config file.
 */
@Mod(modid = "multimine", name = "MultiMine Fork (1.7.10 / GTNH)", version = Tags.VERSION, acceptedMinecraftVersions = "[1.7.10]", guiFactory = "atomicstryker.multimine.client.MultiMineGuiFactory")
public class MultiMine
{
    @Instance("multimine")
    private static MultiMine instance;

    private boolean blockRegenEnabled;
    private long initialBlockRegenDelay;
    private long blockRegenInterval;

    private boolean debugMode;
    public Configuration config;

    @SidedProxy(clientSide = "atomicstryker.multimine.client.ClientProxy", serverSide = "atomicstryker.multimine.common.CommonProxy")
    public static CommonProxy proxy;

    public NetworkHelper networkHelper;

    @EventHandler
    public void preInit(FMLPreInitializationEvent evt)
    {
        networkHelper = new NetworkHelper("AS_MM", PartialBlockPacket.class, PartialBlockRemovalPacket.class);

        config = new Configuration(evt.getSuggestedConfigurationFile());
        config.load();

        loadConfigValues();
        FMLCommonHandler.instance().bus().register(this);

        config.save();

        proxy.onPreInit();
    }

    private void loadConfigValues()
    {
        blockRegenEnabled = config.get("general", "Block Regeneration Enabled", true).getBoolean(true);
        initialBlockRegenDelay = config.get("general", "Initial Block Regen Delay in ms", 5000,
                "Extra wait after the last mining update, in milliseconds; the first step also waits one healing interval.").getInt();
        blockRegenInterval = config.get("general", "Block 10 percent Regen Interval in ms", 1000,
                "Time between each 10% healing step, in milliseconds. Lower values heal faster.").getInt();
        debugMode = config.get("general", "debugMode", false,
                "Log partial-block packets, crack-overlay updates, and regeneration steps to the FML log.").getBoolean(false);
    }

    @SubscribeEvent
    public void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event)
    {
        if ("multimine".equals(event.modID))
        {
            config.save();
            loadConfigValues();
        }
    }

    @EventHandler
    public void load(FMLInitializationEvent evt)
    {
        proxy.onLoad();
    }

    public static MultiMine instance()
    {
        return instance;
    }

    public boolean getBlockRegenEnabled()
    {
        return blockRegenEnabled;
    }

    public long getInitialBlockRegenDelay()
    {
        return initialBlockRegenDelay;
    }

    public long getBlockRegenInterval()
    {
        return blockRegenInterval;
    }

    public void debugPrint(String s)
    {
        if (debugMode)
        {
            FMLCommonHandler.instance().getFMLLogger().info("[MultiMine] " + s);
        }
    }
}
