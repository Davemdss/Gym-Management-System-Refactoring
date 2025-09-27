package id.ac.binus.solution;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileUtils {

    private static final String MEMBERS_FILE = "Members.txt";
    private static final String TRAINERS_FILE = "Trainers.txt";
    private static final String MACHINES_FILE = "Machines.txt";
    private static final String ADMIN_INFO_FILE = "AdminInfo.txt";

    public static List<Member> loadMembers() {
        List<Member> members = new ArrayList<>();
        File file = new File(MEMBERS_FILE);
        if (!file.exists()) {
            System.out.println("\n\t\tNo Previous File Exists. So a New '" + MEMBERS_FILE + "' File is Created\n");
            createEmptyMemberFile(MEMBERS_FILE, 200); 
        }
        try (Scanner input = new Scanner(file)) {
            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] data = line.split("#", -1); 
                if (data.length == 12) { 
                    members.add(new Member(data[0], data[1], data[2], data[3], data[4], data[5], data[6], data[7], data[8], data[9], data[10], data[11]));
                } else if (!line.trim().isEmpty() && !line.equals("null#null#null#null#null#null#null#null#null#null#null#null#")) {
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error loading members from " + MEMBERS_FILE + ": " + e.getMessage());
        }
        return members;
    }

    public static void saveMembers(List<Member> members) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(MEMBERS_FILE))) {
            for (Member member : members) {
                writer.println(member.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving members to " + MEMBERS_FILE + ": " + e.getMessage());
        }
    }

    private static void createEmptyMemberFile(String filePath, int capacity) {
        try (PrintWriter put = new PrintWriter(new FileOutputStream(filePath))) {
            for (int i = 0; i < capacity; i++) {
                put.println("null#null#null#null#null#null#null#null#null#null#null#null#");
            }
        } catch (IOException e) {
            System.out.println("Error creating empty member file " + filePath + ": " + e.getMessage());
        }
    }

    public static List<Trainer> loadTrainers() {
        List<Trainer> trainers = new ArrayList<>();
        File file = new File(TRAINERS_FILE);
        if (!file.exists()) {
            System.out.println("\n\t\tNo Previous File Exists. So a New '" + TRAINERS_FILE + "' File is Created\n");
            createEmptyTrainerFile(TRAINERS_FILE, 20); 
        }
        try (Scanner input = new Scanner(file)) {
            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] data = line.split("#", -1);
                if (data.length == 4) { 
                    trainers.add(new Trainer(data[0], data[1], data[2], data[3]));
                } else if (!line.trim().isEmpty() && !line.equals("null#null#null#null#")) {
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error loading trainers from " + TRAINERS_FILE + ": " + e.getMessage());
        }
        return trainers;
    }

    public static void saveTrainers(List<Trainer> trainers) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(TRAINERS_FILE))) {
            for (Trainer trainer : trainers) {
                writer.println(trainer.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving trainers to " + TRAINERS_FILE + ": " + e.getMessage());
        }
    }

    private static void createEmptyTrainerFile(String filePath, int capacity) {
        try (PrintWriter put = new PrintWriter(new FileOutputStream(filePath))) {
            for (int i = 0; i < capacity; i++) {
                put.println("null#null#null#null#");
            }
        } catch (IOException e) {
            System.out.println("Error creating empty trainer file " + filePath + ": " + e.getMessage());
        }
    }

    public static List<Machine> loadMachines() {
        List<Machine> machines = new ArrayList<>();
        File file = new File(MACHINES_FILE);
        if (!file.exists()) {
            System.out.println("\n\t\tNo Previous File Exists. So a New '" + MACHINES_FILE + "' File is Created\n");
            createEmptyMachineFile(MACHINES_FILE, 15); 
        }
        try (Scanner input = new Scanner(file)) {
            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] data = line.split("#", -1);
                if (data.length == 12) {
                    machines.add(new Machine(data[0], data[1], data[2], data[3],
                            data[4], data[5], data[6], data[7], 
                            data[8], data[9], data[10], data[11])); 
                } else if (!line.trim().isEmpty() && !line.equals("null#null#null#null#null#null#null#null#null#null#null#null#")) {
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error loading machines from " + MACHINES_FILE + ": " + e.getMessage());
        }
        return machines;
    }

    public static void saveMachines(List<Machine> machines) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(MACHINES_FILE))) {
            for (Machine machine : machines) {
                writer.println(machine.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving machines to " + MACHINES_FILE + ": " + e.getMessage());
        }
    }
    
    private static void createEmptyMachineFile(String filePath, int capacity) {
        try (PrintWriter put = new PrintWriter(new FileOutputStream(filePath))) {
            for (int i = 0; i < capacity; i++) {
                put.println("null#null#null#null#null#null#null#null#null#null#null#null#");
            }
        } catch (IOException e) {
            System.out.println("Error creating empty machine file " + filePath + ": " + e.getMessage());
        }
    }

    public static Admin loadAdminInfo() {
        File file = new File(ADMIN_INFO_FILE);
        if (!file.exists()) {
            System.out.println("\n\t\tNo Previous File Exists. So a New '" + ADMIN_INFO_FILE + "' File is Created");
            System.out.println("\nDefault Username: admin");
            System.out.println("Default Password: anything\n");
            Admin defaultAdmin = new Admin("admin", "anything");
            Admin.saveAdminInfo(defaultAdmin, ADMIN_INFO_FILE); 
            return defaultAdmin;
        }

        try (Scanner input = new Scanner(file)) {
            if (input.hasNextLine()) {
                String line = input.nextLine();
                String[] data = line.split("#");
                if (data.length >= 2) {
                    return new Admin(data[0], data[1]);
                } else {
                    System.out.println("AdminInfo.txt is malformed. Using default credentials.");
                }
            } else {
                 System.out.println("AdminInfo.txt is empty. Using default credentials.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error loading admin info from " + ADMIN_INFO_FILE + ": " + e.getMessage() + ". Using default credentials.");
        }
        Admin defaultAdmin = new Admin("admin", "anything");
        Admin.saveAdminInfo(defaultAdmin, ADMIN_INFO_FILE); 
        return defaultAdmin;
    }
}
