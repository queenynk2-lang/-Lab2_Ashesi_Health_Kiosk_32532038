// TASK 0
//Phoebe Nkrumah
//9/26/2025
//Ashesi Health Kiosk
// Welcome line for the program (Project setup)

import java.util.Scanner;
import java.util.Random;

public class HealthKiosk {
    public static void main(String[] args) {

        // Welcome
        System.out.println("Welcome to Ashesi Health Kiosk!");

        // Scanner and random methods
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        // TASK 1
        //Phoebe Nkrumah
        //9/26/2025
        //Ashesi Health Kiosk
        // A visitor selects one of these services by entering a single letter( switch, case handling, simple input.)
        System.out.print("service code (P/L/T/C): ");
        String service_code = input.nextLine().trim().toLowerCase();

        // route customer to desk (switch)
        switch (service_code) {
            case "p":
                System.out.println("Go to: Pharmacy Desk");
                break;
            case "l":
                System.out.println("Go to: Lab Desk");
                break;
            case "t":
                System.out.println("Go to: Triage Desk");
                break;
            case "c":
                System.out.println("Go to: Counseling Desk");
                break;
            default:
                System.out.println("Invalid service code");


                // TASK 2
                //Phoebe Nkrumah
                //9/26/2025
                //Ashesi Health Kiosk
                // For Triangle, the kiosk prints a quick metric.
                // Prompt the user to pick which metric to compute (1=BMI, 2=Dosage, 3=Trig)

                // user must choose healthmetric
                System.out.print("Enter health metric (1=BMI, 2=Dosage, 3=Trig): ");
                double bmiRounded1 = 0.0;   // for Task 5 summary
                int metricForCode = 0;      // for Task 4 code
                int choice = input.nextInt();

                if (choice == 1) {
                    //option a for bmi
                    double weight;
                    double height;
                    double bmi;

                    System.out.print("Enter weight in kg: ");
                    weight = input.nextDouble();

                    System.out.print("Enter height in m: ");
                    height = input.nextDouble();
// bmi for calculation
                    bmi = weight / Math.pow(height, 2);

                    System.out.println("Weight: " + weight + "kg");
                    System.out.println("Height: " + height + "m");
                    System.out.println("BMI: " + Math.round(bmi * 10) / 10.0);

                    if (bmi < 18.5) {
                        System.out.println("Category: Underweight");
                    } else if (bmi >= 18.5 && bmi <= 24.9) {
                        System.out.println("Category: Normal");
                    } else if (bmi >= 25 && bmi <= 29.9) {
                        System.out.println("Category: Overweight");
                    } else {
                        System.out.println("Category: Obese");
                    }

                } else if (choice == 2) {
                    //option b for dosage
                    double dosage;
                    int number_of_tablets;

                    System.out.print("Enter the required dosage in mg: ");
                    dosage = input.nextDouble();
// ensure it is within the boundry of the hospital dosage
                    if (dosage > 250) {
                        System.out.println("Not in pharmacy dispense range");
                    } else {
                        number_of_tablets = (int) Math.ceil(dosage / 250);
                        System.out.println("Number of tablets: " + number_of_tablets);
                    }

                } else if (choice == 3) {
                    //  Option C for trig helper
                    double degrees;
                    double sin_angle;
                    double cos_angle;

                    System.out.print("Enter an angle in degrees: ");
                    degrees = input.nextDouble();

                    // convertion to radians
                    double radians = Math.toRadians(degrees);

                    sin_angle = Math.sin(radians);
                    cos_angle = Math.cos(radians);

                    System.out.println("sin of the angle: " + (Math.round(sin_angle * 1000) / 1000.0));
                    System.out.println("cos of the angle: " + (Math.round(cos_angle * 1000) / 1000.0));

                } else {
                    System.out.println("Invalid choice.");
                }


                // TASK 3
                //Phoebe Nkrumah
                //9/26/2025
                //Ashesi Health Kiosk
                // Student IDs at the kiosk are typed as a pattern: one letter followed by 4 digits
                // (e.g., A1234). You’ll validate the format.
                // Generate random uppercase letter and four digits between 3 and 9 (no loops per constraints)

                char randomChar = (char) (rand.nextInt(26) + 'A'); // A-Z
                int min = 3;
                int max = 9;
                int d1 = rand.nextInt(max - min + 1) + min;
                int d2 = rand.nextInt(max - min + 1) + min;
                int d3 = rand.nextInt(max - min + 1) + min;
                int d4 = rand.nextInt(max - min + 1) + min;

                String id = "" + randomChar + d1 + d2 + d3 + d4; // e.g., A3456

                // validity check
                if (id.length() != 5) {
                    System.out.println("Invalid length.");
                } else if (!Character.isLetter(id.charAt(0))) {
                    System.out.println("Invalid: first char must be a letter");
                } else if (!(Character.isDigit(id.charAt(1)) && Character.isDigit(id.charAt(2))
                        && Character.isDigit(id.charAt(3)) && Character.isDigit(id.charAt(4)))) {
                    System.out.println("Invalid: last 4 must be digits");
                } else {
                    System.out.println("ID is ok");
                }

                System.out.println(id); // print generated ID

                // TASK 4
                //Phoebe Nkrumah
                //9/26/2025
                //Ashesi Health Kiosk
                // The kiosk shows a tiny, obfuscated code on the slip (not strong security—just to deter wandering eyes)
                // Get first name, compute shifted letter, append last two chars of ID, append metricForCode

                System.out.print("Enter first name: ");
                String name = input.nextLine().trim();

                char base = Character.toUpperCase(name.charAt(0));
                char shifted = (char) ('A' + (base - 'A' + 2) % 26);

                // extracting last two chars of validated ID
                String lastTwo = "";
                if (id.length() >= 2) {
                    lastTwo = id.substring(id.length() - 2);
                }
                String finalCode = shifted + lastTwo + "-" + metricForCode;

                System.out.println("Display Code: " + finalCode);

                // TASK 5
                //Phoebe Nkrumah
                //9/26/2025
                //Ashesi Health Kiosk
                // Print a 1-line, human-friendly summary:
                // Pharmacy example: Summary: PHARMACY | ID=A2567 | Code=C56-23
                // Triage example: Summary: TRIAGE | ID=A2567 | BMI=22.9 | Code=C56-23
                // Lab example: Summary: LAB | ID=A2567 | Code=C56-23
                // Counseling example: Summary: COUNSELING | ID=A2567 | Code=C56-23

                String scenario = service_code.toUpperCase();
                switch (scenario) {
                    case "P":
                        System.out.println("Summary: PHARMACY | ID=" + id + " | Code=" + finalCode);
                        break;
                    case "T":
                        // printing BMI to 1 decimal if BMI was used, otherwise print BMI rounded from bmi variable
                        String bmiDisplay = String.format("%.1f", bmiRounded1);
                        System.out.println("Summary: TRIAGE | ID=" + id + " | BMI=" + bmiDisplay + " | Code=" + finalCode);
                        break;
                    case "L":
                        System.out.println("Summary: LAB | ID=" + id + " | Code=" + finalCode);
                        break;
                    case "C":
                        System.out.println("Summary: COUNSELING | ID=" + id + " | Code=" + finalCode);
                        break;
                    default:
                        System.out.println("Invalid scenario entered.");
                }


        }
    }
}
