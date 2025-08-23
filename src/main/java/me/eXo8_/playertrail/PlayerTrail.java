package me.eXo8_.playertrail;

import me.eXo8_.fakeentity.FakeEntityLib;
import me.eXo8_.playertrail.command.PlayerTrailCommand;
import me.eXo8_.playertrail.config.Config;
import me.eXo8_.playertrail.listener.PlayerTrailListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class PlayerTrail extends JavaPlugin
{
    private static PlayerTrail instance;
    private static Config config;
    @Override
    public void onEnable()
    {
        instance = this;

        FakeEntityLib.init(this);

        config = new Config(this);
        config.load();

        getServer().getPluginManager().registerEvents(new PlayerTrailListener(), this);

        var command = getCommand("playertrail");

        if (command != null)
        {
            command.setExecutor(new PlayerTrailCommand());
            command.setTabCompleter(new PlayerTrailCommand());
        }
    }

    @Override
    public void onDisable()
    {
        if (config != null) config.unload();
    }

    public static PlayerTrail getInstance() {
        return instance;
    }

    public static Config getConfiguration() {
        return config;
    }
}
