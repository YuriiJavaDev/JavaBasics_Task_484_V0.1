package com.yurii.pavlenko.app;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Application for analyzing player scores and identifying performance extremes.
 */
public class MatchAnalyticsApp {

    public static void main(String[] args) {
        // Create a list of playerScores using standard utility
        List<Integer> playerScores = Arrays.asList(7, 2, 10, 4, 10, 1);

        // Use Collections.max to find the highest score instantly
        int highestScore = Collections.max(playerScores);

        // Use Collections.min to find the lowest score instantly
        int lowestScore = Collections.min(playerScores);

        // Print results with a clean, context-rich layout
        System.out.println("Match Performance Metrics:");
        System.out.println("Highest Score: " + highestScore);
        System.out.println("Lowest Score: " + lowestScore);
    }
}