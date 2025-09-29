/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.batsmanrunsreport;

/**
 *
 * @author lukef
 */
public class BatsmanStats {

    public static void main(String[] args) {
        // Batsmen
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};

        // Stadiums
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};

        // Runs scored by each batsman at each stadium (2D Array)
        int[][] runs = {
            {5000, 3800, 4200}, // Kingsmead
            {3500, 3700, 3900}, // St Georges
            {6200, 5000, 5200}  // Wanderers
        };

        System.out.println("===== Batsman Runs Report =====\n");

        // runs per stadium
        for (int i = 0; i < stadiums.length; i++) {
            System.out.println("Stadium: " + stadiums[i]);
            for (int j = 0; j < batsmen.length; j++) {
                System.out.println(" - " + batsmen[j] + ": " + runs[i][j] + " runs");
            }
            System.out.println();
        }

        // total runs per batsman (1D array)
        int[] totalRunsPerBatsman = new int[batsmen.length];
        for (int j = 0; j < batsmen.length; j++) {
            for (int i = 0; i < stadiums.length; i++) {
                totalRunsPerBatsman[j] += runs[i][j];
            }
        }

        System.out.println("===== Total Runs Per Batsman =====\n");
        for (int j = 0; j < batsmen.length; j++) {
            System.out.println(batsmen[j] + ": " + totalRunsPerBatsman[j] + " runs");
        }

        // Highest score by a single batsman at each stadium
        System.out.println("\n===== Highest Runs Per Stadium =====\n");
        for (int i = 0; i < stadiums.length; i++) {
            int max = runs[i][0];
            String topBatsman = batsmen[0];
            for (int j = 1; j < batsmen.length; j++) {
                if (runs[i][j] > max) {
                    max = runs[i][j];
                    topBatsman = batsmen[j];
                }
            }
            System.out.println(stadiums[i] + ": " + topBatsman + " scored highest with " + max + " runs");
        }

        // stadium with most total runs scored
        int[] totalRunsPerStadium = new int[stadiums.length];
        for (int i = 0; i < stadiums.length; i++) {
            for (int j = 0; j < batsmen.length; j++) {
                totalRunsPerStadium[i] += runs[i][j];
            }
        }

        int maxStadiumRuns = totalRunsPerStadium[0];
        String topStadium = stadiums[0];
        for (int i = 1; i < stadiums.length; i++) {
            if (totalRunsPerStadium[i] > maxStadiumRuns) {
                maxStadiumRuns = totalRunsPerStadium[i];
                topStadium = stadiums[i];
            }
        }

        System.out.println("\n===== Stadium with Most Total Runs =====");
        System.out.println(topStadium + " with a total of " + maxStadiumRuns + " runs");
    }
}
