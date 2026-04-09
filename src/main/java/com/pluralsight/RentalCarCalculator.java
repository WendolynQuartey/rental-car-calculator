package com.pluralsight;
import java.util.Scanner;

public class RentalCarCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("What date would you like to pick up the car rental? ");
        String pickupDate = scanner.nextLine();

        System.out.print("\nHow many days would you like to use the car rental? ");
        int daysUsingRental = scanner.nextInt();

        scanner.nextLine();

        System.out.print("\nWould you like an electronic toll tag at $3.95 per day? (yes/no) ");
        String hasElectronicToll = scanner.nextLine();

        System.out.print("\nWould you like to use GPS at $2.95 per day? (yes/no) ");
        String hasGPS = scanner.nextLine();

        System.out.print("\nWould you like to access to roadside assistance at $3.95 per day? (yes/no) ");
        String hasAssistance = scanner.nextLine();

        System.out.print("\nHow old are you? ");
        int renterAge = scanner.nextInt();

        scanner.close();

        double totalRentalCost = 29.99;
        totalRentalCost *= daysUsingRental;

        if (renterAge < 25) {
            totalRentalCost -= totalRentalCost * .30;
        }
        if (hasGPS.equalsIgnoreCase("yes")) {
            totalRentalCost += 2.95 * daysUsingRental;
        }

        if (hasElectronicToll.equalsIgnoreCase("yes")) {
            totalRentalCost += 3.95 * daysUsingRental;
        }

        if (hasAssistance.equalsIgnoreCase("yes")) {
            totalRentalCost += 3.95 * daysUsingRental;
        }

        System.out.print("Your total cost is $");
        System.out.format("%.2f", totalRentalCost);
    }
}
