package me.eXo8_.playertrail.config;

import org.bukkit.plugin.java.JavaPlugin;

public class Config extends AbstractConfig
{
    private StepVisibility stepVisibility;
    private String font, resourcePackLink;
    private double randomOffset, baseStep, minStepBlockInterval;
    private int removalTime;

    public Config(JavaPlugin plugin) {
        super(plugin, "config.yml");
    }

    @Override
    public void load()
    {
        this.stepVisibility = StepVisibility.valueOf(config.getString("stepVisibility", "EVERYONE"));

        this.resourcePackLink = config.getString("resourcePackLink", "https://www.dropbox.com/scl/fi/nxq2aefr4zk1fnk9b9b2l/Step-RP.zip?rlkey=sjqszylbl70d2tlxo0qbbrq5d&st=21t44vxx&dl=1");
        this.font = config.getString("font", "✪");

        this.randomOffset = config.getDouble("randomOffset", 0.256);
        this.baseStep = config.getDouble("baseStep", 0.24);
        this.minStepBlockInterval = config.getDouble("minStepBlockInterval", 0.9);

        this.removalTime = config.getInt("removalTime", 300);
    }

    @Override
    public void unload() {

    }

    public StepVisibility getStepVisibility() {
        return stepVisibility;
    }

    public String getFont() {
        return font;
    }

    public String getResourcePackLink() {
        return resourcePackLink;
    }

    public double getRandomOffset() {
        return randomOffset;
    }

    public double getBaseStep() {
        return baseStep;
    }

    public double getMinStepBlockInterval() {
        return minStepBlockInterval;
    }

    public int getRemovalTime() {
        return removalTime;
    }

    public enum StepVisibility
    {
        EVERYONE,
        OWNER_ONLY,
        EVERYONE_EXCEPT_OWNER
    }
}
