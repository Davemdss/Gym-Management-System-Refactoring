package id.ac.binus.solution;

import java.io.IOException;
import java.util.Scanner;

public class ValidationUtils {

    public static String validateName(String name, Scanner input) {
        int count;
        String currentName = name; 

        while (true) {
            if (currentName == null || currentName.trim().isEmpty()) {
                System.out.println("\n\t\t\t\t\tName cannot be empty. Please try again: ");
                currentName = input.nextLine(); 
                continue;
            }
            if (currentName.length() > 30) {
                System.out.println("\n\t\t\t\t\tName too long (max 30 chars). Please try again: ");
                currentName = input.nextLine();
                continue;
            }
            count = 0;
            for (int i = 0; i < currentName.length(); i++) {
                if (!(Character.isLetter(currentName.charAt(i)) || currentName.charAt(i) == '.' || currentName.charAt(i) == ' ')) {
                    System.out.println("\n\t\t\t\tInvalid characters in name. Please use letters, spaces, or periods. Try again: ");
                    count++;
                    break;
                }
            }
            if (count != 0) {
                currentName = input.nextLine();
            } else {
                break;
            }
        }
        return currentName.trim();
    }

    public static String validatePhone(String contactNumber, Scanner input) {
        String currentNumber = contactNumber;
        int count;
        while (true) {
            if (currentNumber == null || currentNumber.trim().isEmpty()) {
                System.out.println("\n\t\tContact number cannot be empty. Correct format is (03XX-XXXXXXX).Try again: ");
                currentNumber = input.nextLine(); 
                continue;
            }
            boolean isValidFormat = currentNumber.length() == 12 &&
                                    currentNumber.charAt(0) == '0' &&
                                    currentNumber.charAt(1) == '3' &&
                                    (Character.isDigit(currentNumber.charAt(2))) && 
                                    (Character.isDigit(currentNumber.charAt(3))) && 
                                    currentNumber.charAt(4) == '-';

            if (!isValidFormat) {
                 System.out.println("\n\t\tInvalid Phone Number format. Correct format is (03XX-XXXXXXX).Try again: ");
                 currentNumber = input.nextLine();
                 continue;
            }
            
            count = 0;
            for (int i = 0; i < currentNumber.length(); i++) {
                if (i == 4) { 
                    if (currentNumber.charAt(i) != '-') {
                        count++; break;
                    }
                    continue;
                }
                if (!Character.isDigit(currentNumber.charAt(i))) {
                    count++;
                    break;
                }
            }

            if (count != 0) {
                System.out.println("\n\t\tInvalid characters in Phone Number. Use digits and one hyphen (03XX-XXXXXXX).Try again: ");
                currentNumber = input.nextLine();
            } else {
                break;
            }
        }
        return currentNumber;
    }
    
    public static String validateRegNoFormat(String regNo, Scanner input, String entityType) throws IOException {
        String currentRegNo = regNo;
        int count;
        while (true) {
            if (currentRegNo == null) {
                System.out.println("\n\t\tRegistration number cannot be null. Please enter a 4-digit " + entityType + " RegNo or 'Y' to return: ");
                currentRegNo = input.nextLine(); 
                continue;
            }
            if (currentRegNo.equalsIgnoreCase("y")) {
                return "Y_EXIT"; 
            }
            if (!(currentRegNo.length() == 4)) {
                System.out.println("\n\t\tInvalid " + entityType + " RegNo format. Please enter exactly 4 digits or 'Y' to return: ");
                currentRegNo = input.nextLine();
            } else {
                count = 0;
                for (int i = 0; i < currentRegNo.length(); i++) {
                    if (!Character.isDigit(currentRegNo.charAt(i))) {
                        System.out.println("\n\t\tInvalid characters in " + entityType + " RegNo. Please use only digits or 'Y' to return: ");
                        count++;
                        break;
                    }
                }
                if (count != 0) {
                    currentRegNo = input.nextLine();
                } else {
                    break;
                }
            }
        }
        return currentRegNo;
    }

    public static String validateDateOfBirth(String dob, Scanner input) {
        String currentDob = dob;
        int dateVal, monthVal, yearVal, count;

        while (true) {
            if (currentDob == null || currentDob.trim().isEmpty()) {
                System.out.println("\n\t\t\t\tDate of Birth cannot be empty. Please enter as (DD/MM/YYYY): ");
                currentDob = input.nextLine();
                continue;
            }
            if (!(currentDob.length() == 10 && currentDob.charAt(2) == '/' && currentDob.charAt(5) == '/')) {
                System.out.println("\n\t\t\t\tInvalid DOB format. Please enter as (DD/MM/YYYY): ");
                currentDob = input.nextLine();
                continue;
            } else {
                count = 0;
                for (int i = 0; i < currentDob.length(); i++) {
                    if (!Character.isDigit(currentDob.charAt(i))) {
                        if (i == 2 || i == 5) continue; 
                        System.out.println("\n\t\t\t\tInvalid characters in DOB. Please use digits and slashes (DD/MM/YYYY): ");
                        count++;
                        break;
                    }
                }
                if (count != 0) {
                    currentDob = input.nextLine();
                    continue;
                }
            }

            try {
                dateVal = Integer.parseInt(currentDob.substring(0, 2));
                monthVal = Integer.parseInt(currentDob.substring(3, 5));
                yearVal = Integer.parseInt(currentDob.substring(6, 10));
            } catch (NumberFormatException e) {
                System.out.println("\n\t\t\t\tInvalid date components. Please enter valid numbers for DD, MM, YY YY: ");
                currentDob = input.nextLine();
                continue;
            }

            boolean isLeap = (yearVal % 400 == 0) || ((yearVal % 4 == 0) && (yearVal % 100 != 0));
            if (monthVal < 1 || monthVal > 12) {
                System.out.println("\n\t\t\t\tInvalid month (" + monthVal + "). Try again: ");
                currentDob = input.nextLine(); continue;
            }
            if (yearVal > 2023 || yearVal < 1922) { 
                System.out.println("\n\t\t\t\tInvalid year (" + yearVal + "). Must be between 1922 and 2023. Try again: ");
                currentDob = input.nextLine(); continue;
            }

            int maxDays = 31;
            if (monthVal == 2) maxDays = isLeap ? 29 : 28;
            else if (monthVal == 4 || monthVal == 6 || monthVal == 9 || monthVal == 11) maxDays = 30;

            if (dateVal < 1 || dateVal > maxDays) {
                System.out.println("\n\t\t\t\tInvalid date (" + dateVal + ") for month " + monthVal + (isLeap && monthVal == 2 ? " (leap year)" : "") + ". Try again: ");
                currentDob = input.nextLine(); continue;
            }
            break; 
        }
        return currentDob;
    }

    public static double validateDoubleInput(String prompt, double min, double max, Scanner input) {
        double value;
        while (true) {
            System.out.print(prompt);
            if (input.hasNextDouble()) {
                value = input.nextDouble();
                input.nextLine(); 
                if (value > min && value < max) {
                    break;
                } else {
                    System.out.printf("\n\t\t\t\tValue out of range (must be > %.2f and < %.2f). Please try once more.\n", min, max);
                }
            } else {
                System.out.println("\n\t\t\t\tInvalid input. Please enter a number.");
                input.nextLine(); 
            }
        }
        return value;
    }
}
