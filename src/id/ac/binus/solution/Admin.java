package id.ac.binus.solution;

import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.IOException;

public class Admin {
    private String username;
    private String password;

    public Admin(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public Admin() {
        this.username = "admin";
        this.password = "anything";
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean verifyLogin(String inputUsername, String inputPassword) {
        return this.username.equals(inputUsername) && this.password.equals(inputPassword);
    }

    public void changeCredentials(Scanner sc) {
        System.out.println("\n\t\t\t\t\t*************************");
        System.out.println("\t\t\t\t\t   Updating Login Info");
        System.out.println("\t\t\t\t\t*************************");
        System.out.println("\n");

        String currentUsernameInput;
        while (true) {
            System.out.print("\nEnter Existing UserName: ");
            currentUsernameInput = sc.nextLine(); 
            if (this.username.equals(currentUsernameInput)) {
                break;
            } else if ("0".equals(currentUsernameInput)) {
                System.out.println("Exiting credential change.");
                System.exit(1); 
            } else {
                System.out.println("\n\tInvalid UserName! Please enter correct UserName or '0' to EXIT ");
            }
        }

        String currentPasswordInput;
        while (true) {
            System.out.print("Enter Existing Password: ");
            currentPasswordInput = sc.nextLine();
            if (this.password.equals(currentPasswordInput)) {
                break;
            } else if ("0".equals(currentPasswordInput)) {
                System.out.println("Exiting credential change.");
                System.exit(1); 
            } else {
                System.out.println("\n\tInvalid Password! Please enter correct password or '0' to EXIT ");
            }
        }
        
        System.out.print("\nEnter new Username: ");
        this.username = sc.nextLine();

        String newPassword;
        while (true) {
            System.out.print("\nEnter new Password (min 8 characters): ");
            newPassword = sc.nextLine();
            if (newPassword.length() < 8) {
                System.out.println("\n\t\t8 characters is the minimum length for a password, kindly enter once again ");
                continue;
            }
            System.out.print("\nPlease confirm Password: ");
            String confirmPassword = sc.nextLine();
            if (newPassword.equals(confirmPassword)) {
                this.password = newPassword;
                break;
            } else {
                System.out.print("\n\t\tNew password and the confirmation password cannot be different. Please try again \n");
            }
        }
        Admin.saveAdminInfo(this, "AdminInfo.txt"); 
        System.out.println();
        System.out.println("\n\t\t\t\t**********************************************");
        System.out.println("\t\t\t\t  Username and Password successfully updated");
        System.out.print("\t\t\t\t**********************************************\n");
        System.out.println("_________________________________________________________________________________________________________\n\n");
    }

    public static void saveAdminInfo(Admin admin, String filePath) {
        try (PrintWriter myFile = new PrintWriter(new FileOutputStream(filePath))) { 
            myFile.print(admin.getUsername() + "#" + admin.getPassword() + "#");
        } catch (IOException e) { 
            System.out.println("\n\t\tError saving AdminInfo to " + filePath + ": " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return username + "#" + password + "#";
    }
}
