import java.util.Scanner;
import java.util.HashMap;

public class ReservationSystem {

    static class Reservation {
        int pnr;
        String name;
        String trainNumber;
        String trainName;
        String classType;
        String journeyDate;
        String fromPlace;
        String toPlace;

        public Reservation(int pnr, String name, String trainNumber, String trainName,
                           String classType, String journeyDate, String fromPlace, String toPlace) {
            this.pnr = pnr;
            this.name = name;
            this.trainNumber = trainNumber;
            this.trainName = trainName;
            this.classType = classType;
            this.journeyDate = journeyDate;
            this.fromPlace = fromPlace;
            this.toPlace = toPlace;
        }

        public void printInfo() {
            System.out.println("PNR Number: " + pnr);
            System.out.println("Name: " + name);
            System.out.println("Train Number: " + trainNumber);
            System.out.println("Train Name: " + trainName);
            System.out.println("Class: " + classType);
            System.out.println("Journey Date: " + journeyDate);
            System.out.println("From: " + fromPlace);
            System.out.println("To: " + toPlace);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<Integer, Reservation> reservations = new HashMap<>();
        int pnrCounter = 1001; // start PNR from 1001

        // Hardcoded user for login
        String userId = "user";
        String password = "pass";

        System.out.println("Welcome to the Online Reservation System");

        // Login with max 3 attempts
        boolean loggedIn = false;
        for (int attempts = 0; attempts < 3; attempts++) {
            System.out.print("Enter User ID: ");
            String inputUser = scanner.nextLine().trim();
            System.out.print("Enter Password: ");
            String inputPass = scanner.nextLine().trim();

            if (inputUser.equals(userId) && inputPass.equals(password)) {
                loggedIn = true;
                break;
            } else {
                System.out.println("Invalid credentials! Try again.");
            }
        }

        if (!loggedIn) {
            System.out.println("Too many failed attempts. Exiting.");
            scanner.close();
            return;
        }

        System.out.println("Login Successful!");

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Make Reservation");
            System.out.println("2. Cancel Reservation");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            String option = scanner.nextLine().trim();

            if (option.equals("1")) {
                // Make reservation
                System.out.println("Enter your name:");
                String name = scanner.nextLine().trim();

                System.out.println("Enter train number:");
                String trainNumber = scanner.nextLine().trim();

                System.out.println("Enter train name:");
                String trainName = scanner.nextLine().trim();

                System.out.println("Enter class type (Sleeper/AC/General):");
                String classType = scanner.nextLine().trim();

                System.out.println("Enter journey date (YYYY-MM-DD):");
                String journeyDate = scanner.nextLine().trim();

                System.out.println("From:");
                String fromPlace = scanner.nextLine().trim();

                System.out.println("To:");
                String toPlace = scanner.nextLine().trim();

                Reservation r = new Reservation(pnrCounter, name, trainNumber, trainName,
                        classType, journeyDate, fromPlace, toPlace);

                reservations.put(pnrCounter, r);
                System.out.println("Reservation successful! Your PNR is " + pnrCounter);
                pnrCounter++;

            } else if (option.equals("2")) {
                // Cancel reservation
                System.out.println("Enter your PNR number:");
                String pnrStr = scanner.nextLine().trim();

                try {
                    int pnr = Integer.parseInt(pnrStr);
                    if (reservations.containsKey(pnr)) {
                        Reservation res = reservations.get(pnr);
                        System.out.println("Reservation details:");
                        res.printInfo();

                        System.out.println("Do you want to cancel this reservation? (yes/no)");
                        String confirm = scanner.nextLine().trim();
                        if (confirm.equalsIgnoreCase("yes")) {
                            reservations.remove(pnr);
                            System.out.println("Reservation cancelled.");
                        } else {
                            System.out.println("Cancellation aborted.");
                        }
                    } else {
                        System.out.println("No reservation found with that PNR.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid PNR input!");
                }

            } else if (option.equals("3")) {
                System.out.println("Thank you for using the system. Goodbye!");
                break;
            } else {
                System.out.println("Invalid option, please choose again.");
            }
        }

        scanner.close();
    }
}
