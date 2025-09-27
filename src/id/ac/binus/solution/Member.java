package id.ac.binus.solution;

import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Member {
    private String regNo;
    private String firstName;
    private String lastName;
    private String dob; 
    private String gender;
    private String weight; 
    private String height; 
    private String fitnessProgram;
    private String contactNumber;
    private String trainerRegNo; 
    private String workoutSession; 
    private String membership;

    public Member(String regNo, String firstName, String lastName, String dob, String gender,
                  String weight, String height, String fitnessProgram, String contactNumber,
                  String trainerRegNo, String workoutSession, String membership) {
        this.regNo = regNo;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.gender = gender;
        this.weight = weight;
        this.height = height;
        this.fitnessProgram = fitnessProgram;
        this.contactNumber = contactNumber;
        this.trainerRegNo = trainerRegNo;
        this.workoutSession = workoutSession;
        this.membership = membership;
    }

    public Member() {
        this.regNo = "null"; this.firstName = "null"; this.lastName = "null"; this.dob = "null";
        this.gender = "null"; this.weight = "null"; this.height = "null"; this.fitnessProgram = "null";
        this.contactNumber = "null"; this.trainerRegNo = "null"; this.workoutSession = "null"; this.membership = "null";
    }

    public String getRegNo() { return regNo; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getDob() { return dob; }
    public String getGender() { return gender; }
    public String getWeight() { return weight; }
    public String getHeight() { return height; }
    public String getFitnessProgram() { return fitnessProgram; }
    public String getContactNumber() { return contactNumber; }
    public String getTrainerRegNo() { return trainerRegNo; }
    public String getWorkoutSession() { return workoutSession; }
    public String getMembership() { return membership; }

    public void setRegNo(String regNo) { this.regNo = regNo; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setDob(String dob) { this.dob = dob; }
    public void setGender(String gender) { this.gender = gender; }
    public void setWeight(String weight) { this.weight = weight; }
    public void setHeight(String height) { this.height = height; }
    public void setFitnessProgram(String fitnessProgram) { this.fitnessProgram = fitnessProgram; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    public void setTrainerRegNo(String trainerRegNo) { this.trainerRegNo = trainerRegNo; }
    public void setWorkoutSession(String workoutSession) { this.workoutSession = workoutSession; }
    public void setMembership(String membership) { this.membership = membership; }

    @Override
    public String toString() {
        return (regNo == null ? "null" : regNo) + "#" +
               (firstName == null ? "null" : firstName) + "#" +
               (lastName == null ? "null" : lastName) + "#" +
               (dob == null ? "null" : dob) + "#" +
               (gender == null ? "null" : gender) + "#" +
               (weight == null ? "null" : weight) + "#" +
               (height == null ? "null" : height) + "#" +
               (fitnessProgram == null ? "null" : fitnessProgram) + "#" +
               (contactNumber == null ? "null" : contactNumber) + "#" +
               (trainerRegNo == null ? "null" : trainerRegNo) + "#" +
               (workoutSession == null ? "null" : workoutSession) + "#" +
               (membership == null ? "null" : membership) + "#";
    }

    public static void displayMemberDetails(Member member, List<Trainer> trainers) {
        if (member == null || member.getRegNo() == null || "null".equals(member.getRegNo())) {
            System.out.println("\n\t\tMember data is not available or invalid.");
            return;
        }
        System.out.println("\n_________________________________________________________________________________________________________");
        System.out.println();
        System.out.println("\t\t\t\t\t* Data of " + member.getFirstName() + " " + member.getLastName() + " *");
        System.out.println("_________________________________________________________________________________________________________\n");
        System.out.println("\n-> Registration Number: " + member.getRegNo());
        System.out.println("\n-> First Name: " + member.getFirstName());
        System.out.println("\n-> Last Name: " + member.getLastName());
        System.out.println("\n-> Date Of Birth: " + member.getDob());
        System.out.println("\n-> Gender: " + member.getGender());
        System.out.println("\n-> Weight: " + member.getWeight() + ("null".equals(member.getWeight()) || member.getWeight() == null ? "" : " KG"));
        System.out.println("\n-> Height: " + member.getHeight() + ("null".equals(member.getHeight()) || member.getHeight() == null ? "" : " Ft"));
        System.out.println("\n-> Fitness Program: " + member.getFitnessProgram());
        System.out.println("\n-> Contact Number: " + member.getContactNumber());

        String trainerName = "No Trainer......";
        if (member.getTrainerRegNo() != null && !"null".equalsIgnoreCase(member.getTrainerRegNo()) && !"None".equalsIgnoreCase(member.getTrainerRegNo())) {
            boolean foundTrainer = false;
            for (Trainer t : trainers) {
                if (t != null && t.getRegNo() != null && member.getTrainerRegNo().equals(t.getRegNo())) {
                    trainerName = t.getName();
                    foundTrainer = true;
                    break;
                }
            }
            if (!foundTrainer) {
                trainerName = "Trainer RegNo: " + member.getTrainerRegNo() + " (Not Found)";
            }
        } else if ("None".equalsIgnoreCase(member.getTrainerRegNo())) {
             trainerName = "None";
        }

        System.out.println("\n-> Trainer: " + trainerName);
        System.out.println("\n-> Workout Session: " + member.getWorkoutSession());
        System.out.println("\n-> MemberShip: " + member.getMembership());
        System.out.println("_________________________________________________________________________________________________________");
    }

    public static void viewAllMembers(List<Member> membersList) {
        int d = 0;
        System.out.println("\n_________________________________________________________________________________________________________");
        System.out.println("   Reg. No.       "+" |   "+ " Sessions     " + "  |        Names");
        System.out.println("___________________|___________________|_________________________________________________________________");
        for (Member member : membersList) {
            if (member != null && member.getRegNo() != null && !"null".equals(member.getRegNo())) {
                d++;
                System.out.printf("%-3d %-15s| \t%-15s|\t%s %s\n",d,member.getRegNo(),member.getWorkoutSession(),member.getFirstName(),member.getLastName());
            }
        }
        if (d == 0) {
            System.out.println("No members to display.");
        }
        System.out.println("___________________|___________________|_________________________________________________________________\n");
    }
    
    private static Member findMemberByRegNoInternal(List<Member> membersList, String regNo) {
        for (Member member : membersList) {
            if (member != null && member.getRegNo() != null && member.getRegNo().equals(regNo)) {
                return member;
            }
        }
        return null;
    }

    public static void handleDisplaySingleMemberDetails(Scanner sc, List<Member> membersList, List<Trainer> trainersList) throws IOException {
        System.out.println("\n" + "_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t\tDetails Of Members \n\n");
        System.out.println("Enter registration Number (e.g., 1234): ");
        System.out.println("OR 'Y' to return");
        
        String regNoInput = ValidationUtils.validateRegNoFormat(sc.nextLine(), sc, "Member");
        if ("Y_EXIT".equals(regNoInput)) return;

        Member foundMember = findMemberByRegNoInternal(membersList, regNoInput);
        if (foundMember != null && !"null".equals(foundMember.getRegNo())) {
            Member.displayMemberDetails(foundMember, trainersList);
        } else {
            System.out.print("\n\t\tMember not found with RegNo: " + regNoInput + "\n");
        }
    }
    
    public static boolean handleAddNewMember(Scanner sc, List<Member> membersList, List<Trainer> trainersList, GymManagementSystem gmsContext) throws IOException {
        System.out.println("_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t\tAdding New Member\n\n");
    
        int availableIndex = -1;
        for (int i = 0; i < membersList.size(); i++) {
            if (membersList.get(i) == null || "null".equals(membersList.get(i).getRegNo())) {
                availableIndex = i;
                break;
            }
        }
        if (availableIndex == -1 && membersList.size() >= 200) { 
             System.out.println("\n\t\t\t\tSorry, No Membership available (Reached capacity).");
             return false;
        }

        Member newMember = new Member();

        String regNo;
        boolean isUnique;
        Random random = new Random();
        do {
            regNo = String.valueOf(1000 + random.nextInt(8999)); 
            isUnique = true;
            for (Member m : membersList) { 
                if (m != null && regNo.equals(m.getRegNo())) {
                    isUnique = false;
                    break;
                }
            }
        } while (!isUnique);
        newMember.setRegNo(regNo);
        System.out.println("\n\t\tGenerated Registration Number is ==> " + regNo + "\n");

        System.out.print("Enter the first name of Member: ");
        newMember.setFirstName(ValidationUtils.validateName(sc.nextLine(), sc));

        System.out.print("\nEnter the last name of Member: ");
        newMember.setLastName(ValidationUtils.validateName(sc.nextLine(), sc));

        System.out.print("\nEnter Date Of Birth (DD/MM/YYYY): ");
        newMember.setDob(ValidationUtils.validateDateOfBirth(sc.nextLine(), sc));

        System.out.println("\n\nSelect Gender ");
        System.out.println("1- Male"); System.out.println("2- Female"); System.out.println("3- Other");
        System.out.print("Enter Choice (1-3): ");
        String genderChoice = sc.nextLine();
        while (!genderChoice.matches("1|2|3")) {
            System.out.println("\n\t\t\t\tWrong choice! Please select valid choice (1-3): ");
            genderChoice = sc.nextLine();
        }
        if (genderChoice.equals("1")) newMember.setGender("Male");
        else if (genderChoice.equals("2")) newMember.setGender("Female");
        else newMember.setGender("Other");

        double weightVal = ValidationUtils.validateDoubleInput("\nEnter Weight in Kg (e.g., 70.5): ", 0, 300, sc);
        newMember.setWeight(String.valueOf(weightVal)); 

        double heightVal = ValidationUtils.validateDoubleInput("\nEnter Height in Ft (e.g., 5.8): ", 0, 10, sc);
        newMember.setHeight(String.valueOf(heightVal)); 

        System.out.println("\nSelect your fitness Program");
        System.out.println("1- Weight Loss"); System.out.println("2- Muscle Gain"); System.out.println("3- Shredding");
        System.out.print("Enter the choice(1-3): ");
        String programChoice = sc.nextLine();
        while (!programChoice.matches("1|2|3")) {
            System.out.println("\n\t\t\t\tWrong choice! Please Select Valid Choice (1-3): ");
            programChoice = sc.nextLine();
        }
        if (programChoice.equals("1")) newMember.setFitnessProgram("Weight Loss");
        else if (programChoice.equals("2")) newMember.setFitnessProgram("Muscle Gain");
        else newMember.setFitnessProgram("Shredding");
        
        System.out.print("\nEnter Contact Number (Format ==> 03XX-XXXXXXX): ");
        newMember.setContactNumber(ValidationUtils.validatePhone(sc.nextLine(), sc));

        System.out.println("\n\nNeed Trainer! ");
        System.out.print("Press 'Y' for Yes and 'N' for No: ");
        String needTrainerChoice = sc.nextLine().toUpperCase();
        while (!needTrainerChoice.equals("Y") && !needTrainerChoice.equals("N")) {
            System.out.println("\n\t\t\t\tInvalid. Choice must be Y/N \n");
            System.out.print("Enter choice as 'Y' or 'N': ");
            needTrainerChoice = sc.nextLine().toUpperCase();
        }

        if (needTrainerChoice.equals("Y")) {
            System.out.println("\n\nFollowing Trainers are Available: \n");
            Trainer.viewAllTrainers(trainersList); 
            if (trainersList.stream().allMatch(t -> t == null || "null".equals(t.getRegNo()))) {
                 System.out.println("No trainers available at the moment. Member will be without a trainer.");
                 newMember.setTrainerRegNo("None");
            } else {
                System.out.print("\nEnter Registration number of Trainer from list You want (or 'Y' to skip trainer selection): ");
                String trainerRegNoInput;
                Trainer assignedTrainer = null;
                while (true) {
                    trainerRegNoInput = ValidationUtils.validateRegNoFormat(sc.nextLine(), sc, "Trainer");
                     if ("Y_EXIT".equals(trainerRegNoInput)) { 
                        System.out.println("Trainer selection skipped. Assigning 'None'.");
                        newMember.setTrainerRegNo("None");
                        break; 
                    }
                    assignedTrainer = gmsContext.findTrainerByRegNo(trainerRegNoInput); 
                    if (assignedTrainer != null && !"null".equals(assignedTrainer.getRegNo())) {
                        newMember.setTrainerRegNo(assignedTrainer.getRegNo());
                        break;
                    } else {
                        System.out.println("\n\t\tTrainer with RegNo " + trainerRegNoInput + " not found. Please try again or 'Y' to skip.");
                    }
                }
            }
        } else {
            newMember.setTrainerRegNo("None");
        }

        System.out.println("\nSelect Workout Session : ");
        System.out.println("1- Morning"); System.out.println("2- Evening");
        System.out.print("Enter the choice(1-2): ");
        String sessionChoice = sc.nextLine();
        while (!sessionChoice.matches("1|2")) {
            System.out.println("\n\t\t\t\tInvalid choice. Please Select the valid choice (1-2): ");
            sessionChoice = sc.nextLine();
        }
        if (sessionChoice.equals("1")) newMember.setWorkoutSession("Morning");
        else newMember.setWorkoutSession("Evening");

        System.out.println();
        System.out.println("\n\tSelect Your MemberShip: \n");
        boolean withTrainer = !("None".equals(newMember.getTrainerRegNo()) || newMember.getTrainerRegNo() == null || "null".equals(newMember.getTrainerRegNo()));
        if (withTrainer) {
            System.out.println("MemberShip Rates with Trainer");
            System.out.println("1- One Year (80,000PKR)"); System.out.println("2- Six Month (40,000PKR)");
            System.out.println("3- Three Month (20,000PKR)"); System.out.println("4- One Month (10,000PKR)");
        } else {
            System.out.println("MemberShip Rates without Trainer");
            System.out.println("1- One Year (50,000PKR)"); System.out.println("2- Six Month (25,000PKR)");
            System.out.println("3- Three Month (12,000PKR)"); System.out.println("4- One Month (5,000PKR)");
        }
        System.out.print("Select Your Choice (1-4): ");
        String membershipChoice = sc.nextLine();
        while (!membershipChoice.matches("1|2|3|4")) {
            System.out.println("\n\t\t\t\tInvalid choice. Please Select the valid choice (1-4): ");
            membershipChoice = sc.nextLine();
        }
        switch (membershipChoice) {
            case "1": newMember.setMembership(withTrainer ? "One Year (80,000PKR)" : "One Year (50,000PKR)"); break;
            case "2": newMember.setMembership(withTrainer ? "Six Month (40,000PKR)" : "Six Month (25,000PKR)"); break;
            case "3": newMember.setMembership(withTrainer ? "Three Month (20,000PKR)" : "Three Month (12,000PKR)"); break;
            case "4": newMember.setMembership(withTrainer ? "One Month (10,000PKR)" : "One Month (5,000PKR)"); break;
        }
        
        if (availableIndex != -1) {
            membersList.set(availableIndex, newMember);
        } else {
            membersList.add(newMember);
        }
        System.out.println("\n\n\t\t\t\tMember Added Successfully.");
        return true;
    }

    public static boolean handleModifyMember(Scanner sc, List<Member> membersList, List<Trainer> trainersList, GymManagementSystem gmsContext) throws IOException {
        System.out.println("\n_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t\tModify Member Details");
        System.out.print("\nEnter Registration Number of the member to modify (or 'Y' to return): ");
        String regNoInput = ValidationUtils.validateRegNoFormat(sc.nextLine(), sc, "Member");
        if ("Y_EXIT".equals(regNoInput)) return false;

        Member memberToModify = findMemberByRegNoInternal(membersList, regNoInput);

        if (memberToModify == null || "null".equals(memberToModify.getRegNo())) {
            System.out.print("\n\t\tMember Not FOUND with RegNo: " + regNoInput + "\n");
            return false;
        }
        
        System.out.println("\n_________________________________________________________________________________________________________\n");
        System.out.println("\t\t\t\t* Modifying Details of " + memberToModify.getFirstName() + " " + memberToModify.getLastName() + " (RegNo: " + memberToModify.getRegNo() + ") *");

        while (true) {
            System.out.println("\nWhat do you want to modify: ");
            System.out.println("1- First Name"); System.out.println("2- Last Name");
            System.out.println("3- Weight"); System.out.println("4- Height");
            System.out.println("5- Trainer"); System.out.println("6- Contact Number");
            System.out.println("7- Fitness Program"); System.out.println("8- Workout Session");
            System.out.println("9- Membership (Note: Changing trainer might affect this)");
            System.out.println("0- Finish Modifying this Member");
            System.out.print("Enter choice: ");
            String modChoice = sc.nextLine();

            switch (modChoice) {
                case "1":
                    System.out.print("\nEnter new First Name: ");
                    memberToModify.setFirstName(ValidationUtils.validateName(sc.nextLine(), sc));
                    System.out.println("\t\t\t\tFirst Name Updated Successfully!");
                    break;
                case "2":
                    System.out.print("\nEnter new Last Name: ");
                    memberToModify.setLastName(ValidationUtils.validateName(sc.nextLine(), sc));
                    System.out.println("\t\t\t\tLast Name Updated Successfully!");
                    break;
                case "3":
                    double newWeight = ValidationUtils.validateDoubleInput("\nEnter new Weight in Kg: ", 0, 300, sc);
                    memberToModify.setWeight(String.valueOf(newWeight));
                    System.out.println("\t\t\t\tWeight Updated Successfully!");
                    break;
                case "4":
                    double newHeight = ValidationUtils.validateDoubleInput("\nEnter new Height in Ft: ", 0, 10, sc);
                    memberToModify.setHeight(String.valueOf(newHeight));
                    System.out.println("\t\t\t\tHeight Updated Successfully!");
                    break;
                case "5":
                    System.out.println("\n\nTrainers Details are as Follows! ");
                    Trainer.viewAllTrainers(trainersList);
                    System.out.print("\nEnter registration number of the new trainer (or 'None' to remove, 'Y' to keep current): ");
                    String trainerInput = sc.nextLine();
                    if (trainerInput.equalsIgnoreCase("Y")) {
                        System.out.println("\t\t\t\tTrainer assignment unchanged.");
                        break;
                    }
                    if (trainerInput.equalsIgnoreCase("None")) {
                        memberToModify.setTrainerRegNo("None");
                        System.out.println("\t\t\t\tTrainer removed successfully!");
                    } else {
                        String validTrainerRegNo = ValidationUtils.validateRegNoFormat(trainerInput, sc, "Trainer");
                        if ("Y_EXIT".equals(validTrainerRegNo)) {
                             System.out.println("\t\t\t\tTrainer assignment unchanged.");
                             break; 
                        }
                        Trainer foundTrainer = gmsContext.findTrainerByRegNo(validTrainerRegNo);
                        if (foundTrainer != null && !"null".equals(foundTrainer.getRegNo())) {
                            memberToModify.setTrainerRegNo(foundTrainer.getRegNo());
                            System.out.println("\t\t\t\tTrainer Updated Successfully!");
                        } else {
                            System.out.println("\n\t\t\t\tTrainer with RegNo " + validTrainerRegNo + " not found. Assignment unchanged.");
                        }
                    }
                    System.out.println("\n\t\tNote: Trainer status changed. Please review and update membership if necessary (Option 9).");
                    break;
                case "6":
                    System.out.print("\nEnter new Contact Number (03XX-XXXXXXX): ");
                    memberToModify.setContactNumber(ValidationUtils.validatePhone(sc.nextLine(), sc));
                    System.out.println("\t\t\t\tContact Number Updated Successfully!");
                    break;
                case "7":
                    System.out.println("\nSelect new fitness Program");
                    System.out.println("1- Weight Loss"); System.out.println("2- Muscle Gain"); System.out.println("3- Shredding");
                    System.out.print("Enter Your Choice: ");
                    String progChoice = sc.nextLine();
                     while (!progChoice.matches("1|2|3")) {
                        System.out.println("\n\t\t\t\tWrong choice! Please Select Valid Choice (1-3): ");
                        progChoice = sc.nextLine();
                    }
                    if (progChoice.equals("1")) memberToModify.setFitnessProgram("Weight Loss");
                    else if (progChoice.equals("2")) memberToModify.setFitnessProgram("Muscle Gain");
                    else memberToModify.setFitnessProgram("Shredding");
                    System.out.println("\t\t\t\tFitness Program Updated Successfully!");
                    break;
                case "8":
                    System.out.println("\nSelect new Workout Session : ");
                    System.out.println("1- Morning"); System.out.println("2- Evening");
                    System.out.print("Enter Your Choice: ");
                    String sessChoice = sc.nextLine();
                    while (!sessChoice.matches("1|2")) {
                        System.out.print("\n\t\t\t\tInvalid choice. Choose between 1-2: ");
                        sessChoice = sc.nextLine();
                    }
                    if (sessChoice.equals("1")) memberToModify.setWorkoutSession("Morning");
                    else memberToModify.setWorkoutSession("Evening");
                    System.out.println("\t\t\t\tWorkout Session Updated Successfully!");
                    break;
                case "9": 
                    System.out.println("\n\tCurrent Trainer: " + (memberToModify.getTrainerRegNo() == null || "null".equals(memberToModify.getTrainerRegNo()) || "None".equalsIgnoreCase(memberToModify.getTrainerRegNo()) ? "None" : memberToModify.getTrainerRegNo()));
                    boolean withTrainer = !(memberToModify.getTrainerRegNo() == null || "null".equals(memberToModify.getTrainerRegNo()) || "None".equalsIgnoreCase(memberToModify.getTrainerRegNo()));
                    if (withTrainer) {
                        System.out.println("MemberShip Rates with Trainer");
                        System.out.println("1- One Year (80,000PKR)"); System.out.println("2- Six Month (40,000PKR)");
                        System.out.println("3- Three Month (20,000PKR)"); System.out.println("4- One Month (10,000PKR)");
                    } else {
                        System.out.println("MemberShip Rates without Trainer");
                        System.out.println("1- One Year (50,000PKR)"); System.out.println("2- Six Month (25,000PKR)");
                        System.out.println("3- Three Month (12,000PKR)"); System.out.println("4- One Month (5,000PKR)");
                    }
                    System.out.print("Select New Membership (1-4): ");
                    String memChoice = sc.nextLine();
                    while (!memChoice.matches("1|2|3|4")) {
                        System.out.println("\n\t\t\t\tInvalid choice. Please Select (1-4): ");
                        memChoice = sc.nextLine();
                    }
                    switch (memChoice) {
                        case "1": memberToModify.setMembership(withTrainer ? "One Year (80,000PKR)" : "One Year (50,000PKR)"); break;
                        case "2": memberToModify.setMembership(withTrainer ? "Six Month (40,000PKR)" : "Six Month (25,000PKR)"); break;
                        case "3": memberToModify.setMembership(withTrainer ? "Three Month (20,000PKR)" : "Three Month (12,000PKR)"); break;
                        case "4": memberToModify.setMembership(withTrainer ? "One Month (10,000PKR)" : "One Month (5,000PKR)"); break;
                    }
                    System.out.println("\t\t\t\tMembership Updated Successfully!");
                    break;
                case "0":
                    System.out.println("\nFinished modifying member: " + memberToModify.getFirstName());
                    return true; 
                default:
                    System.out.println("\n\t\t\t\tInvalid choice. Please choose from the list.");
            }
            System.out.println("_________________________________________________________________________________________________________");
        }
    }

    public static boolean handleDeleteMember(Scanner sc, List<Member> membersList, List<Machine> machinesList) throws IOException {
        System.out.print("\n\nEnter the RegNo of the member to delete (or 'Y' to return): ");
        String regNoInput = ValidationUtils.validateRegNoFormat(sc.nextLine(), sc, "Member");
        if ("Y_EXIT".equals(regNoInput)) return false;

        Member memberToDelete = null;
        int memberIndex = -1;
        for (int i = 0; i < membersList.size(); i++) {
            if (membersList.get(i) != null && membersList.get(i).getRegNo().equals(regNoInput)) {
                memberToDelete = membersList.get(i);
                memberIndex = i;
                break;
            }
        }

        if (memberToDelete == null || "null".equals(memberToDelete.getRegNo())) {
            System.out.println("\nMember with RegNo " + regNoInput + " not found.");
            return false;
        }

        System.out.print("\nMember found: " + memberToDelete.getFirstName() + " " + memberToDelete.getLastName() +
                         "\nDo you want to Delete this member? (Y/N): ");
        String confirm = sc.nextLine().toUpperCase();
        while (!confirm.equals("Y") && !confirm.equals("N")) {
            System.out.println("\n\t\t\t\tIncorrect Choice. Enter 'Y' or 'N': ");
            confirm = sc.nextLine().toUpperCase();
        }

        if (confirm.equals("Y")) {
            membersList.set(memberIndex, new Member()); 
            Machine.cancelAllBookingsForMember(machinesList, regNoInput);
            System.out.println("\n\t\t\t\tMembership removed successfully, and any machine bookings cancelled.");
            return true;
        } else {
            System.out.println("\nDeletion cancelled.");
            return false;
        }
    }


    public static void unassignTrainerFromMembers(List<Member> allMembers, String trainerRegNo) {
        if (trainerRegNo == null || "null".equals(trainerRegNo)) return;
        for (Member member : allMembers) {
            if (member != null && trainerRegNo.equals(member.getTrainerRegNo())) {
                member.setTrainerRegNo("None");
            }
        }
    }
}
