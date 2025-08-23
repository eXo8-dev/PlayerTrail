package me.eXo8_.playertrail.config;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;

abstract public class AbstractConfig
{
    private final JavaPlugin plugin;

    protected FileConfiguration config;
    private final File configFile;

    public AbstractConfig(JavaPlugin plugin, String configName)
    {
        this.plugin = plugin;

        File dataFolder = plugin.getDataFolder();

        if (!dataFolder.exists())
            dataFolder.mkdirs();

        this.configFile = new File(dataFolder, configName);

        if (!this.configFile.exists())
            plugin.saveResource(configName, false);

        this.config = YamlConfiguration.loadConfiguration(this.configFile);
    }

    public abstract void load();
    public abstract void unload();

    public void save() {
        try { config.save(configFile); }
        catch (IOException e) { plugin.getLogger().severe("Failed to save config: " + configFile.getName()); }
    }

    public void reload()
    {
        this.config = YamlConfiguration.loadConfiguration(this.configFile);
        unload();
        load();
    }

    public FileConfiguration getConfig() {
        return config;
    }
}