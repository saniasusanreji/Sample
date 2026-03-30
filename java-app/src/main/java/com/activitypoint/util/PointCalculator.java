package com.activitypoint.util;

public class PointCalculator {
    public static int calculatePoints(int level, String participationType, String eventType) {
        if (participationType == null) {
            participationType = "Participated";
        }
        if (eventType == null) {
            eventType = "Individual";
        }

        int[] participated = {0, 1, 5, 10, 20, 40};
        int[] winnerIndividual = {0, 2, 10, 10, 20, 40};
        int[] winnerGroup = {0, 2, 10, 15, 25, 40};

        if (participationType.equalsIgnoreCase("Winner")) {
            if (eventType.equalsIgnoreCase("Group")) {
                return winnerGroup[Math.max(1, Math.min(level, 5))];
            }
            return winnerIndividual[Math.max(1, Math.min(level, 5))];
        }

        return participated[Math.max(1, Math.min(level, 5))];
    }
}
