package id.ac.binus.solution;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Machine {
    private String serialNo;
    private String name;
    private String weight; 
    private String exercise; 
    
    private String[] morningBookings = new String[4];
    private String[] eveningBookings = new String[4];

    public Machine(String serialNo, String name, String weight, String exercise,
                   String mb1, String mb2, String mb3, String mb4,
                   String eb1, String eb2, String eb3, String eb4) {
        this.serialNo = serialNo;
        this.name = name;
        this.weight = weight;
        this.exercise = exercise;
        this.morningBookings[0] = mb1 == null || mb1.trim().isEmpty() ? "null" : mb1;
        this.morningBookings[1] = mb2 == null || mb2.trim().isEmpty() ? "null" : mb2;
        this.morningBookings[2] = mb3 == null || mb3.trim().isEmpty() ? "null" : mb3;
        this.morningBookings[3] = mb4 == null || mb4.trim().isEmpty() ? "null" : mb4;
        this.eveningBookings[0] = eb1 == null || eb1.trim().isEmpty() ? "null" : eb1;
        this.eveningBookings[1] = eb2 == null || eb2.trim().isEmpty() ? "null" : eb2;
        this.eveningBookings[2] = eb3 == null || eb3.trim().isEmpty() ? "null" : eb3;
        this.eveningBookings[3] = eb4 == null || eb4.trim().isEmpty() ? "null" : eb4;
    }

    public Machine() {
        this.serialNo = "null";
        this.name = "null";
        this.weight = "null";
        this.exercise = "null";
        Arrays.fill(morningBookings, "null");
        Arrays.fill(eveningBookings, "null");
    }

    public String getSerialNo() { return serialNo; }
    public String getName() { return name; }
    public String getWeight() { return weight; }
    public String getExercise() { return exercise; }
    public String[] getMorningBookings() { return morningBookings; }
    public String[] getEveningBookings() { return eveningBookings; }

    public void setSerialNo(String serialNo) { this.serialNo = serialNo; }
    public void setName(String name) { this.name = name; }
    public void setWeight(String weight) { this.weight = weight; }
    public void setExercise(String exercise) { this.exercise = exercise; }
    
    public String getMorningBookingSlot(int slotIndex) {
        if (slotIndex >= 0 && slotIndex < 4) {
            return this.morningBookings[slotIndex];
        }
        return "error"; 
    }
    public String getEveningBookingSlot(int slotIndex) {
        if (slotIndex >= 0 && slotIndex < 4) {
            return this.eveningBookings[slotIndex];
        }
        return "error";
    }

    public boolean bookSlot(String memberRegNo, String session) {
        if (memberRegNo == null || "null".equals(memberRegNo) || memberRegNo.trim().isEmpty()) {
            System.out.println("Error: Invalid member registration number for booking.");
            return false;
        }

        String[] slotsToBook = "Morning".equalsIgnoreCase(session) ? morningBookings : eveningBookings;

        for (String bookedMember : slotsToBook) {
            if (memberRegNo.equals(bookedMember)) {
                return false; 
            }
        }

        for (int i = 0; i < slotsToBook.length; i++) {
            if ("null".equals(slotsToBook[i])) {
                slotsToBook[i] = memberRegNo;
                return true; 
            }
        }
        return false; 
    }

    public boolean cancelSlot(String memberRegNo, String session) {
         if (memberRegNo == null || "null".equals(memberRegNo) || memberRegNo.trim().isEmpty()) {
            return false; 
        }
        String[] slotsToCancel = "Morning".equalsIgnoreCase(session) ? morningBookings : eveningBookings;
        boolean cancelled = false;
        for (int i = 0; i < slotsToCancel.length; i++) {
            if (memberRegNo.equals(slotsToCancel[i])) {
                slotsToCancel[i] = "null";
                cancelled = true;
            }
        }
        return cancelled;
    }

    public void resetBookingsForSession(String sessionType) {
        if ("Morning".equalsIgnoreCase(sessionType) || "Both".equalsIgnoreCase(sessionType)) {
            Arrays.fill(morningBookings, "null");
        }
        if ("Evening".equalsIgnoreCase(sessionType) || "Both".equalsIgnoreCase(sessionType)) {
            Arrays.fill(eveningBookings, "null");
        }
    }
    
    public int getAvailableSlots(String session) {
        String[] slots = "Morning".equalsIgnoreCase(session) ? morningBookings : eveningBookings;
        int count = 0;
        for (String slot : slots) {
            if ("null".equals(slot)) {
                count++;
            }
        }
        return count;
    }

    public boolean isBookedByMember(String memberRegNo, String session) {
        if (memberRegNo == null || "null".equals(memberRegNo) || memberRegNo.trim().isEmpty()) return false;
        String[] slots = "Morning".equalsIgnoreCase(session) ? morningBookings : eveningBookings;
        for (String slot : slots) {
            if (memberRegNo.equals(slot)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public String toString() {
        return serialNo + "#" + name + "#" + weight + "#" + exercise + "#" +
               morningBookings[0] + "#" + morningBookings[1] + "#" + morningBookings[2] + "#" + morningBookings[3] + "#" +
               eveningBookings[0] + "#" + eveningBookings[1] + "#" + eveningBookings[2] + "#" + eveningBookings[3] + "#";
    }

    public static void displayMachineDetails(Machine machine) {
        if (machine == null || "null".equals(machine.getSerialNo()) || machine.getSerialNo() == null) {
            System.out.println("\n\t\tMachine data is not available or invalid.");
            return;
        }
        System.out.println("\n_________________________________________________________________________________________________________");
        System.out.println();
        System.out.println("\t\t\t\t* Details of " + machine.getName() + " *");
        System.out.println("_________________________________________________________________________________________________________\n");
        System.out.println("-> Serial Number: " + machine.getSerialNo());
        System.out.println("-> Machine Name: " + machine.getName());
        System.out.println("-> Weight: " + machine.getWeight());
        System.out.println("-> Exercise: " + machine.getExercise());
        System.out.println("_________________________________________________________________________________________________________\n");
    }

    public static void viewAllMachines(List<Machine> machinesList) {
        System.out.println("_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t\tList Of Machines  ");
        System.out.println("_________________________________________________________________________________________________________");
        System.out.println("\nSerial No."+"\t  "+ "\tNames\n");
        boolean found = false;
        for (Machine machine : machinesList) {
            if (machine != null && machine.getSerialNo() != null && !"null".equals(machine.getSerialNo())) {
                System.out.println(machine.getSerialNo() + "\t\t| \t" + machine.getName());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No machines to display.");
        }
        System.out.println("_________________________________________________________________________________________________________");
    }
    
    private static Machine findMachineBySerialNoInternal(List<Machine> machinesList, String serialNo) {
        for (Machine machine : machinesList) {
            if (machine != null && machine.getSerialNo() != null && machine.getSerialNo().equals(serialNo)) {
                return machine;
            }
        }
        return null;
    }

    public static void handleDisplaySingleMachineDetails(Scanner sc, List<Machine> machinesList) throws IOException {
        System.out.println("_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t\tDetails Of A Machine ");
        System.out.print("\n\nEnter Serial Number (e.g., 1234) or 'Y' to return: ");
        String serialNoInput = ValidationUtils.validateRegNoFormat(sc.nextLine(), sc, "Machine Serial"); 
        if ("Y_EXIT".equals(serialNoInput)) return;

        Machine foundMachine = findMachineBySerialNoInternal(machinesList, serialNoInput);
        if (foundMachine != null && !"null".equals(foundMachine.getSerialNo())) {
            Machine.displayMachineDetails(foundMachine);
        } else {
            System.out.println("\n\t\tMachine not found with SerialNo: " + serialNoInput);
        }
    }

    public static boolean handleAddNewMachine(Scanner sc, List<Machine> machinesList) throws IOException {
        System.out.println("_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t\tAdd New Machine\n\n");
        
        int availableIndex = -1;
        for (int i = 0; i < machinesList.size(); i++) {
            if (machinesList.get(i) == null || "null".equals(machinesList.get(i).getSerialNo())) {
                availableIndex = i;
                break;
            }
        }
        if (availableIndex == -1 && machinesList.size() >= 15) { 
             System.out.println("\n\t\t\t\tSorry, there is no space for New Machine (Reached capacity).");
             return false;
        }

        Machine newMachine = new Machine(); 

        String serialNo;
        boolean isUnique;
        Random random = new Random();
        do {
            serialNo = String.valueOf(1000 + random.nextInt(8999)); 
            isUnique = true;
            for (Machine m : machinesList) {
                if (m != null && serialNo.equals(m.getSerialNo())) {
                    isUnique = false;
                    break;
                }
            }
        } while (!isUnique);
        newMachine.setSerialNo(serialNo);
        System.out.println("\t\tGenerated Serial Number is ==> " + serialNo);

        System.out.print("\nEnter the name of Machine: ");
        newMachine.setName(ValidationUtils.validateName(sc.nextLine(), sc));

        double weightVal = ValidationUtils.validateDoubleInput("\nEnter Machine Weight in Kg (e.g., 100.0, enter 0 if not applicable): ", -1, 1000, sc);
        newMachine.setWeight(String.valueOf(weightVal) + " KG");

        System.out.println("\nExercise Type: ");
        System.out.println("1- Chest"); System.out.println("2- Back"); System.out.println("3- Bicep");
        System.out.println("4- Triceps"); System.out.println("5- ABS"); System.out.println("6- Shoulders");
        System.out.println("7- Legs"); System.out.println("8- Others");
        System.out.print("Enter choice (1-8): ");
        String exChoice = sc.nextLine();
        while(!exChoice.matches("[1-8]")) {
            System.out.println("\n\t\t\t\tWrong choice! Select Valid Choice (1-8): ");
            exChoice = sc.nextLine();
        }
        switch(exChoice) {
            case "1": newMachine.setExercise("Chest"); break;
            case "2": newMachine.setExercise("Back"); break;
            case "3": newMachine.setExercise("Bicep"); break;
            case "4": newMachine.setExercise("Triceps"); break;
            case "5": newMachine.setExercise("ABS"); break;
            case "6": newMachine.setExercise("Shoulders"); break;
            case "7": newMachine.setExercise("Legs"); break;
            case "8": newMachine.setExercise("Others"); break;
        }
        
        if (availableIndex != -1) {
            machinesList.set(availableIndex, newMachine);
        } else {
            machinesList.add(newMachine);
        }
        System.out.println("\n\t\t\t\t   Machine Added Successfully.");
        return true;
    }

    public static boolean handleDeleteMachine(Scanner sc, List<Machine> machinesList) throws IOException {
        System.out.print("\n\nEnter the Serial No. of the machine to delete (or 'Y' to return): ");
        String serialNoInput = ValidationUtils.validateRegNoFormat(sc.nextLine(), sc, "Machine Serial");
        if ("Y_EXIT".equals(serialNoInput)) return false;

        Machine machineToDelete = null;
        int machineIndex = -1;
        for (int i = 0; i < machinesList.size(); i++) {
            if (machinesList.get(i) != null && machinesList.get(i).getSerialNo().equals(serialNoInput)) {
                machineToDelete = machinesList.get(i);
                machineIndex = i;
                break;
            }
        }

        if (machineToDelete == null || "null".equals(machineToDelete.getSerialNo())) {
            System.out.println("\nMachine with SerialNo " + serialNoInput + " not found.");
            return false;
        }

        System.out.print("\nMachine found: " + machineToDelete.getName() + "\nDo you want to Delete this machine? (Its bookings will be cleared) (Y/N): ");
        String confirm = sc.nextLine().toUpperCase();
         while (!confirm.equals("Y") && !confirm.equals("N")) {
            System.out.println("\n\t\t\t\tIncorrect. Input must be Y or N \n");
            System.out.print("Enter Choice again: ");
            confirm = sc.nextLine().toUpperCase();
        }

        if (confirm.equals("Y")) {
             machinesList.set(machineIndex, new Machine()); 
            System.out.println("\n\t\t\t\tMachine removed successfully (and bookings cleared).");
            return true;
        } else {
            System.out.println("\nDeletion cancelled.");
            return false;
        }
    }

    public static void cancelAllBookingsForMember(List<Machine> allMachines, String memberRegNo) {
        if (memberRegNo == null || "null".equals(memberRegNo) || memberRegNo.trim().isEmpty()) return;
        for (Machine machine : allMachines) {
            if (machine != null && !"null".equals(machine.getSerialNo())) {
                machine.cancelSlot(memberRegNo, "Morning");
                machine.cancelSlot(memberRegNo, "Evening");
            }
        }
    }
}
