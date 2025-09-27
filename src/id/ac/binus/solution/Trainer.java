package id.ac.binus.solution;

import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Trainer {
    private String regNo;
    private String name;
    private String gender;
    private String contactNumber;

    public Trainer(String regNo, String name, String gender, String contactNumber) {
        this.regNo = regNo;
        this.name = name;
        this.gender = gender;
        this.contactNumber = contactNumber;
    }

    public Trainer() {
        this.regNo = "null"; this.name = "null"; this.gender = "null"; this.contactNumber = "null";
    }

    public String getRegNo() { return regNo; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public String getContactNumber() { return contactNumber; }

    public void setRegNo(String regNo) { this.regNo = regNo; }
    public void setName(String name) { this.name = name; }
    public void setGender(String gender) { this.gender = gender; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    @Override
    public String toString() {
        return (regNo == null ? "null" : regNo) + "#" +
               (name == null ? "null" : name) + "#" +
               (gender == null ? "null" : gender) + "#" +
               (contactNumber == null ? "null" : contactNumber) + "#";
    }

    public static void viewAllTrainers(List<Trainer> trainersList) {
        System.out.println("_________________________________________________________________________________________________________");
        System.out.println("No."+ "\tReg. No.\tNames");
        System.out.println("_________________________________________________________________________________________________________");
        int j = 1;
        boolean found = false;
        for (Trainer trainer : trainersList) {
            if (trainer != null && trainer.getRegNo() != null && !"null".equals(trainer.getRegNo())) {
                System.out.println((j++) + ".\t" + trainer.getRegNo() + " \t\t" + trainer.getName());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No trainers to display.");
        }
        System.out.println("_________________________________________________________________________________________________________\n");
    }

    public static void displayTrainerDetail(Trainer trainer, List<Member> membersList) {
        if (trainer == null || trainer.getRegNo() == null || "null".equals(trainer.getRegNo())) {
            System.out.println("\n\t\tTrainer data is not available or invalid.");
            return;
        }
        System.out.println("\n_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t\tDetails of " + trainer.getName());
        System.out.println("\n-> Reg. No: " + trainer.getRegNo());
        System.out.println("-> Trainer's Name: " + trainer.getName());
        System.out.println("-> Gender: " + trainer.getGender());
        System.out.println("-> Contact Number: " + trainer.getContactNumber());
        System.out.println("-> Members:");
        int a = 0;
        for (Member member : membersList) {
            if (member != null && member.getTrainerRegNo() != null && trainer.getRegNo().equals(member.getTrainerRegNo())) {
                a++;
                System.out.println("   " + a + "-" + member.getFirstName() + " " + member.getLastName() + " (RegNo: " + member.getRegNo() + ")");
            }
        }
        if (a == 0) {
            System.out.println("   Trainer has No Members....");
        }
        System.out.println("_________________________________________________________________________________________________________");
    }
    
    private static Trainer findTrainerByRegNoInternal(List<Trainer> trainersList, String regNo) {
        for (Trainer trainer : trainersList) {
            if (trainer != null && trainer.getRegNo() != null && trainer.getRegNo().equals(regNo)) {
                return trainer;
            }
        }
        return null;
    }

    public static void handleDisplaySingleTrainerDetails(Scanner sc, List<Trainer> trainersList, List<Member> membersList) throws IOException {
        System.out.println("_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t\tTrainers' Details");
        System.out.print("\n\nEnter registration number of trainer (or 'Y' to return): ");
        String regNoInput = ValidationUtils.validateRegNoFormat(sc.nextLine(), sc, "Trainer");
        if ("Y_EXIT".equals(regNoInput)) return;

        Trainer foundTrainer = findTrainerByRegNoInternal(trainersList, regNoInput);
        if (foundTrainer != null && !"null".equals(foundTrainer.getRegNo())) {
            Trainer.displayTrainerDetail(foundTrainer, membersList);
        } else {
            System.out.println("\n\t\t\tSorry! Trainer not Found with RegNo: " + regNoInput);
        }
        System.out.println("_________________________________________________________________________________________________________");
    }

    public static boolean handleAddNewTrainer(Scanner sc, List<Trainer> trainersList) throws IOException {
        System.out.println("\t\t\t\t\tAdding New Trainer\n\n");
        
        int availableIndex = -1;
        for (int i = 0; i < trainersList.size(); i++) {
            if (trainersList.get(i) == null || "null".equals(trainersList.get(i).getRegNo())) {
                availableIndex = i;
                break;
            }
        }
         if (availableIndex == -1 && trainersList.size() >= 20) { 
             System.out.println("\n\t\t\t\tSorry, there is No available Vacancy for trainers (Reached capacity).");
             return false;
        }

        Trainer newTrainer = new Trainer();
        String regNo;
        boolean isUnique;
        Random random = new Random();
        do {
            regNo = String.valueOf(1000 + random.nextInt(8999)); 
            isUnique = true;
            for (Trainer t : trainersList) {
                if (t != null && regNo.equals(t.getRegNo())) {
                    isUnique = false;
                    break;
                }
            }
        } while (!isUnique);
        newTrainer.setRegNo(regNo);
        System.out.println("\n\n\t\tGenerated Registration Number is " + regNo);

        System.out.print("\nEnter the name of Trainer: ");
        newTrainer.setName(ValidationUtils.validateName(sc.nextLine(), sc));

        System.out.println("\nSelect gender: ");
        System.out.println("1- Male"); System.out.println("2- Female"); System.out.println("3- Others");
        System.out.print("Enter Choice(1-3): ");
        String genderChoice = sc.nextLine();
        while (!genderChoice.matches("1|2|3")) {
            System.out.println("\n\t\t\t\tWrong Choice! Please enter valid choice (1-3): ");
            genderChoice = sc.nextLine();
        }
        if (genderChoice.equals("1")) newTrainer.setGender("Male");
        else if (genderChoice.equals("2")) newTrainer.setGender("Female");
        else newTrainer.setGender("Other");

        System.out.print("\nEnter contact Number (03XX-XXXXXXX): ");
        newTrainer.setContactNumber(ValidationUtils.validatePhone(sc.nextLine(), sc));
        
        if (availableIndex != -1) {
            trainersList.set(availableIndex, newTrainer);
        } else {
            trainersList.add(newTrainer);
        }
        System.out.println("\n\t\t\t\t Trainer Added Successfully.");
        return true;
    }

    public static boolean handleModifyTrainer(Scanner sc, List<Trainer> trainersList) throws IOException {
        System.out.println("\n\nTrainers are as follows:");
        Trainer.viewAllTrainers(trainersList);
        
        System.out.print("\nEnter Registration number of trainer You want to Modify \n(or 'Y' to return): ");
        String regNoInput = ValidationUtils.validateRegNoFormat(sc.nextLine(), sc, "Trainer");
        if ("Y_EXIT".equals(regNoInput)) return false;

        Trainer trainerToModify = findTrainerByRegNoInternal(trainersList, regNoInput);
        if (trainerToModify == null || "null".equals(trainerToModify.getRegNo())) {
            System.out.println("\n\t\tTrainer with RegNo " + regNoInput + " not found.");
            return false;
        }
        
        System.out.println("\nModifying Trainer: " + trainerToModify.getName() + " (RegNo: " + trainerToModify.getRegNo() + ")");
        while (true) {
            System.out.println("\nWhat do you want to modify?");
            System.out.println("1- Name");
            System.out.println("2- Contact Number");
            System.out.println("0- Finish Modifying this Trainer");
            System.out.print("Enter Your Choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("\n\nEnter new Trainer's Name: ");
                    trainerToModify.setName(ValidationUtils.validateName(sc.nextLine(), sc));
                    System.out.println("\n\t\t\t\tName Updated Successfully");
                    break;
                case "2":
                    System.out.print("\n\nEnter new Contact Number (03XX-XXXXXXX): ");
                    trainerToModify.setContactNumber(ValidationUtils.validatePhone(sc.nextLine(), sc));
                    System.out.println("\n\t\t\t\tContact Number Updated Successfully");
                    break;
                case "0":
                    System.out.println("\nFinished modifying trainer: " + trainerToModify.getName());
                    return true; 
                default:
                    System.out.println("\n\t\t\t\tWrong Choice! Please enter a valid option.");
            }
            System.out.println("__________________________________________________________________________________________________________\n\n");
        }
    }

    public static boolean handleDeleteTrainer(Scanner sc, List<Trainer> trainersList, List<Member> membersList) throws IOException {
        System.out.print("\n\nEnter the Registration Number of the trainer to delete (or 'Y' to return): ");
        String regNoInput = ValidationUtils.validateRegNoFormat(sc.nextLine(), sc, "Trainer");
        if ("Y_EXIT".equals(regNoInput)) return false;

        Trainer trainerToDelete = null;
        int trainerIndex = -1;
        for (int i = 0; i < trainersList.size(); i++) {
            if (trainersList.get(i) != null && trainersList.get(i).getRegNo().equals(regNoInput)) {
                trainerToDelete = trainersList.get(i);
                trainerIndex = i;
                break;
            }
        }

        if (trainerToDelete == null || "null".equals(trainerToDelete.getRegNo())) {
            System.out.println("\nTrainer with RegNo " + regNoInput + " not found.");
            return false;
        }

        System.out.print("\nTrainer found: " + trainerToDelete.getName() + "\nDo you want to Delete this trainer? (Y/N): ");
        String confirm = sc.nextLine().toUpperCase();
        while (!confirm.equals("Y") && !confirm.equals("N")) {
            System.out.println("\n\t\t\t\tInvalid Choice. Enter 'Y' or 'N': ");
            confirm = sc.nextLine().toUpperCase();
        }

        if (confirm.equals("Y")) {
            trainersList.set(trainerIndex, new Trainer()); 
            Member.unassignTrainerFromMembers(membersList, regNoInput);
            
            System.out.println("\n\n\t\t\t\tTrainer removed successfully.");
            System.out.println("\t\t\t\tAffected members have been updated to 'None' for trainer assignment.");
            System.out.println("\t\t\t\tPlease review their membership status if it was trainer-dependent.");
            return true;
        } else {
            System.out.println("\nDeletion cancelled.");
            return false;
        }
    }
}
