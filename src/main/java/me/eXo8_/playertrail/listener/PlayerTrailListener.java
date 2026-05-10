package me.eXo8_.playertrail.listener;

import com.destroystokyo.paper.event.player.PlayerJumpEvent;
import me.eXo8_.playertrail.PlayerTrail;
import me.eXo8_.playertrail.trail.Trail;
import me.eXo8_.playertrail.trail.TrailManager;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class PlayerTrailListener implements Listener
{
    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        var player = e.getPlayer();

        String url = PlayerTrail.getConfiguration().getResourcePackLink();
        UUID packId = UUID.nameUUIDFromBytes(url.getBytes(StandardCharsets.UTF_8));

        player.addResourcePack(
                packId,
                url,
                null,
                "Please download the Step Resource Pack!",
                false
        );

        var visibility = PlayerTrail.getConfiguration().getStepVisibility();

        TrailManager.getEntities().forEach(entity -> {
            boolean show = switch (visibility) {
                case OWNER_ONLY -> entity.getPlayerId().equals(player.getUniqueId());
                case EVERYONE_EXCEPT_OWNER -> !entity.getPlayerId().equals(player.getUniqueId());
                default -> false;
            };
            if (show) entity.getTextDisplay().show(player);
        });
    }

    @EventHandler
    public void onWalk(PlayerMoveEvent e) {
        handleStep(e.getPlayer(), e.getFrom(), e.getTo());
    }

    @EventHandler
    public void onFall(PlayerJumpEvent e) {
        handleStep(e.getPlayer(), e.getFrom(), e.getTo());
    }

    private void handleStep(Player player, Location from, Location to)
    {
        boolean positionChanged = from.getX() != to.getX() ||
                                  from.getY() != to.getY() ||
                                  from.getZ() != to.getZ();
        boolean yawOrPitchChanged = from.getYaw() != to.getYaw() ||
                                    from.getPitch() != to.getPitch();

        if (!positionChanged && yawOrPitchChanged) return;
        if (!player.isOnGround()) return;

        if (hasNearbyTrail(to)) return;

        boolean isLeft = TrailManager.toggleStepSide(player.getUniqueId());
        var trail = new Trail(player.getUniqueId(), isLeft);
        trail.spawn();
    }


    private boolean hasNearbyTrail(Location loc) {
        double radius = PlayerTrail.getConfiguration().getMinStepBlockInterval();
        double radiusSquared = radius * radius;

        for (Trail trail : TrailManager.getEntities()) {
            Location trailLoc = trail.getTextDisplay().getLocation();

            if (trailLoc.getWorld() != null && trailLoc.getWorld().equals(loc.getWorld())) {

                if (trailLoc.distanceSquared(loc) <= radiusSquared) {
                    return true;
                }
            }
        }

        return false;
    }
}
