/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lukef
 */
import java.util.Scanner;

public class RunApplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== Enter Batsman Run Details =====");
        System.out.print("Enter Batsman Name: ");
        String batsman = input.nextLine();

        System.out.print("Enter Stadium Name: ");
        String stadium = input.nextLine();

        System.out.print("Enter Total Runs Scored: ");
        int runs = input.nextInt();

        // Create object of CricketRunsScored
        CricketRunsScored crs = new CricketRunsScored(batsman, stadium, runs);

        // Print the report
        crs.printReport();

        input.close();
    }
}

