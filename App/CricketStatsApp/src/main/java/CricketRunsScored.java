/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lukef
 */
public class CricketRunsScored extends Cricket {

    public CricketRunsScored(String batsman, String stadium, int runs) {
        super(batsman, stadium, runs);
    }

    public void printReport() {
        System.out.println("\n===== Cricket Runs Report =====");
        System.out.println("Batsman Name : " + getBatsman());
        System.out.println("Stadium      : " + getStadium());
        System.out.println("Total Runs   : " + getRunsScrored());
        System.out.println("================================");
    }
}

