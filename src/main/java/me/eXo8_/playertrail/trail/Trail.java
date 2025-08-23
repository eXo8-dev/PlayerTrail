package me.eXo8_.playertrail.trail;

import me.eXo8_.fakeentity.FakeEntityLib;
import me.eXo8_.fakeentity.abstraction.entity.FakeTextDisplay;
import me.eXo8_.playertrail.PlayerTrail;
import me.eXo8_.playertrail.config.Config;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.Transformation;
import org.joml.AxisAngle4f;
import org.joml.Vector3f;

import java.util.Random;
import java.util.UUID;

public class Trail {
    private static final Random RANDOM = new Random();

    private final UUID playerId;
    private final boolean isLeft;
    private FakeTextDisplay textDisplay;

    public Trail(UUID id, boolean isLeft) {
        this.playerId = id;
        this.isLeft = isLeft;
    }

    public void spawn()
    {
        Player player = Bukkit.getPlayer(playerId);
        if (player == null) return;
        Location spawnLocation = calculateSpawnLocation(player);
        this.textDisplay = createTextDisplay(spawnLocation, player);
        showEntity(player);
        scheduleRemoval();
        TrailManager.addStep(this);
    }

    private Location calculateSpawnLocation(Player player)
    {
        Location loc = player.getLocation();
        double baseStep = PlayerTrail.getConfiguration().getBaseStep();
        double randomOffset = PlayerTrail.getConfiguration().getRandomOffset();

        float yaw = loc.getYaw();
        double yawRad = Math.toRadians(yaw);

        double sideMultiplier = isLeft ? 1 : -1;
        double offsetX = -Math.sin(yawRad) * baseStep * sideMultiplier;
        double offsetZ = Math.cos(yawRad) * baseStep * sideMultiplier;

        double randomX = (RANDOM.nextDouble() - 0.5) * randomOffset * 2;
        double randomZ = (RANDOM.nextDouble() - 0.5) * randomOffset * 2;

        return new Location(
                loc.getWorld(),
                loc.getX() + offsetX + randomX,
                loc.getY(),
                loc.getZ() + offsetZ + randomZ
        );
    }

    private FakeTextDisplay createTextDisplay(Location location, Player player) {
        var scaleValue = 0.9f + (1.1f - 0.9f) * RANDOM.nextFloat();
        var scale = new Vector3f(scaleValue, scaleValue, scaleValue);

        Transformation transformation = new Transformation(
                new Vector3f(0, 0, 0),
                new AxisAngle4f(0, 0, 0, 0),
                scale,
                new AxisAngle4f(0, 0, 0, 0)
        );

        var entity = FakeEntityLib.getEntityHandler().textDisplay(location);

        entity.setBackgroundColor(Color.fromARGB(0, 0, 0, 0));
        entity.setTransformation(transformation);
        entity.setText(PlayerTrail.getConfiguration().getFont());
        entity.setRotation(-90, player.getYaw());

        return entity;
    }

    private void showEntity(Player player) {
        Config.StepVisibility visibility = PlayerTrail.getConfiguration().getStepVisibility();
        switch (visibility) {
            case EVERYONE -> textDisplay.spawn();
            case OWNER_ONLY -> textDisplay.show(player);
            case EVERYONE_EXCEPT_OWNER -> Bukkit.getOnlinePlayers()
                    .stream()
                    .filter(p -> !p.getUniqueId().equals(playerId))
                    .forEach(textDisplay::show);
        }
    }

    private void scheduleRemoval() {
        Bukkit.getScheduler().runTaskLater(
                PlayerTrail.getInstance(),
                () -> TrailManager.deleteStep(this),
                PlayerTrail.getConfiguration().getRemovalTime()
        );
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public boolean isLeft() {
        return isLeft;
    }

    public FakeTextDisplay getTextDisplay() {
        return textDisplay;
    }
}