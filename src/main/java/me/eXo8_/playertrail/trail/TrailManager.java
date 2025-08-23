package me.eXo8_.playertrail.trail;

import java.util.*;

public class TrailManager
{
    private static final List<Trail> entities = new ArrayList<>();
    private static final Map<UUID, Boolean> lastStepMap = new HashMap<>();

    public static List<Trail> getEntities() {
        return Collections.unmodifiableList(entities);
    }

    public static void addStep(Trail step) {
        entities.add(step);
    }

    public static void deleteStep(Trail step)
    {
        entities.remove(step);
        lastStepMap.remove(step.getPlayerId());
        step.getTextDisplay().delete();
    }

    public static boolean toggleStepSide(UUID playerId)
    {
        boolean isLeft = !lastStepMap.getOrDefault(playerId, false);
        lastStepMap.put(playerId, isLeft);
        return isLeft;
    }

    public static boolean getLastStepSide(UUID playerId) {
        return lastStepMap.getOrDefault(playerId, false);
    }
}
