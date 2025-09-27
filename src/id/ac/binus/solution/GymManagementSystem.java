package id.ac.binus.solution;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class GymManagementSystem {

    private List<Member> membersList;
    private List<Trainer> trainersList;
    private List<Machine> machinesList;
    private Admin admin;
    private Scanner sc; 

    private static final String MEMBERS_FILE_PATH = "Members.txt";
    private static final String TRAINERS_FILE_PATH = "Trainers.txt";
    private static final String MACHINES_FILE_PATH = "Machines.txt";
    private static final String ADMIN_INFO_FILE_PATH = "AdminInfo.txt";


    public GymManagementSystem() {
        sc = new Scanner(System.in);
        loadData();
    }

    private void loadData() {
        membersList = FileUtils.loadMembers();
        trainersList = FileUtils.loadTrainers();
        machinesList = FileUtils.loadMachines();
        admin = FileUtils.loadAdminInfo();
    }

    private void saveData() {
        FileUtils.saveMembers(membersList);
        FileUtils.saveTrainers(trainersList);
        FileUtils.saveMachines(machinesList);
        Admin.saveAdminInfo(admin, ADMIN_INFO_FILE_PATH); 
    }

    public void displayWelcomeInterface() {
        System.out.println("____________________________________________________________________________");
        System.out.println("                            WELCOME TO SYSTEM");
        System.out.println("____________________________________________________________________________");
        System.out.println("****************************************************************************");
        System.out.println("********************* _______  * _____  ***** **");
        System.out.println("********************* |  _____| * |  ___| ***** ** ** **");
        System.out.println("********************* | |___    * | |     ***** ***___________*** **");
        System.out.println("********************* |  ___|   * | |     ***** ****-----------**** **");
        System.out.println("********************* | |       * | |___  ***** *** Stone Man *** **");
        System.out.println("********************* |_|       * |_____| ***** ** GYM    ** **");
        System.out.println("********************* * ***** **");
        System.out.println("************************ FITNESS CLUB  ************************************");
        System.out.println("****************************************************************************");
        System.out.println("* * * WHEN LIFE GIVES YOU PAIN.....GO TO THE GYM   * * * *");
        System.out.println("____________________________________________________________________________\n");
    }

    public void login() throws IOException {
        System.out.println("\n\n1. Login");
        System.out.println("2. Change Login Credentials");
        System.out.println("0. Quit Program");
        System.out.print("Enter Your Choice: ");
        String cho = sc.nextLine();

        while (!cho.equals("1") && !cho.equals("2") && !cho.equals("0")) {
            System.out.println("\n\n\t\tInvalid Choice.....Please Choose between 0-2\n");
            System.out.print("Enter Your Choice: ");
            cho = sc.nextLine();
        }

        if (cho.equals("1")) {
            System.out.println("\n\n\t\t\t\t**********************");
            System.out.println("\t\t\t\t     SYSTEM LOGIN     ");
            System.out.println("\t\t\t\t  Login Into Account  ");
            System.out.println("\t\t\t\t**********************");
            System.out.print("\nEnter UserName: ");
            String uName = sc.nextLine();
            boolean isValidUserName = false;
            do {
                if (admin.getUsername().equals(uName)) {
                    isValidUserName = true;
                } else {
                    System.out.println("\n\tInvalid User Name! Please enter correct User Name or '0' to EXIT\n");
                    System.out.print("Enter UserName: ");
                    uName = sc.nextLine();
                    if (uName.equals("0")) System.exit(1);
                }
            } while (!isValidUserName);

            System.out.print("\nEnter Password: ");
            String password = sc.nextLine();
            boolean isValidPassword = false;
            do {
                if (admin.getPassword().equals(password)) {
                    isValidPassword = true;
                } else {
                    System.out.println("\n\tInvalid Password! Please enter correct password or '0' to EXIT\n");
                    System.out.print("Enter Password: ");
                    password = sc.nextLine();
                    if (password.equals("0")) System.exit(1);
                }
            } while (!isValidPassword);
            displayAdminDetails();
            mainMenu();

        } else if (cho.equals("2")) {
            admin.changeCredentials(sc);
            saveData(); 
            login();
        } else { 
            System.out.println("Exiting program. Goodbye!");
            saveData(); 
            System.exit(0);
        }
    }
    
    private void displayAdminDetails() {
        System.out.println("\n\n_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t\tAdmin Details");
        System.out.println(" Admin Name : " + " Mr.Haris Awaan"); 
        System.out.println("\n GYM Timings: ");
        System.out.println("Morning Time: " + 5 + "am - " + 11 + "am");
        System.out.println("Evening Time: " + 4 + "pm - " + 11 + "pm");
        System.out.println("_________________________________________________________________________________________________________");
    }

    public void mainMenu() throws IOException {
        while (true) {
            System.out.println("\n\t\t\t\t\t***************");
            System.out.println("\t\t\t\t\t** MAIN MENU **");
            System.out.println("\t\t\t\t\t***************\n");
            System.out.println("1. Member Management");
            System.out.println("2. Trainer Management");
            System.out.println("3. Machine Management");
            System.out.println("4. Machine Booking");
            System.out.println("0. Logout");
            System.out.println("00. Exit Program");
            System.out.print("\nEnter Your Choice: ");
            String cho = sc.nextLine();

            while (!cho.matches("1|2|3|4|0|00")) { 
                System.out.println("\n\t\tInvalid Choice.....Please Choose a valid option.\n");
                System.out.print("Enter Your Choice: ");
                cho = sc.nextLine();
            }

            switch (cho) {
                case "1": memberMenu(); break;
                case "2": trainerMenu(); break;
                case "3": machineMenu(); break;
                case "4": bookingMenu(); break;
                case "0":
                    System.out.println("\n\t\t\t\t\t****************");
                    System.out.println("\t\t\t\t\t     LOGOUT     ");
                    System.out.println("\t\t\t\t\t Have a nice Day");
                    System.out.println("\t\t\t\t\t****************\n\n\n");
                    saveData(); 
                    login(); 
                    return; 
                case "00":
                    System.out.println("Exiting program. Goodbye!");
                    saveData(); 
                    System.exit(0);
                    break;
            }
        }
    }

    private void memberMenu() throws IOException {
        while (true) {
            System.out.println("\n\t\t\t\t\t--- Member Options ---");
            System.out.println("1- Details of a Member");
            System.out.println("2- View All Members");
            System.out.println("3- Modify Member Details");
            System.out.println("4- Add New Member");
            System.out.println("5- Delete Member");
            System.out.println("6- Back To Main Menu");
            System.out.print("Enter choice (1-6): ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": Member.handleDisplaySingleMemberDetails(sc, membersList, trainersList); break;
                case "2": Member.viewAllMembers(membersList); break;
                case "3": if (Member.handleModifyMember(sc, membersList, trainersList, this)) saveData(); break;
                case "4": if (Member.handleAddNewMember(sc, membersList, trainersList, this)) saveData(); break;
                case "5": if (Member.handleDeleteMember(sc, membersList, machinesList)) saveData(); break;
                case "6": return; 
                default: System.out.println("\n\t\t\t\tWrong Choice! Select choice from (1-6)");
            }
        }
    }
    
    private void trainerMenu() throws IOException {
         while (true) {
            System.out.println("\n\t\t\t\t\t--- Trainer Options ---");
            System.out.println("1- View All Trainers");
            System.out.println("2- Detail of a Trainer");
            System.out.println("3- Add New Trainer");
            System.out.println("4- Modify Trainer Details");
            System.out.println("5- Delete Trainer");
            System.out.println("6- Back To Main Menu");
            System.out.print("Enter choice (1-6): ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": Trainer.viewAllTrainers(trainersList); break;
                case "2": Trainer.handleDisplaySingleTrainerDetails(sc, trainersList, membersList); break;
                case "3": if (Trainer.handleAddNewTrainer(sc, trainersList)) saveData(); break;
                case "4": if (Trainer.handleModifyTrainer(sc, trainersList)) saveData(); break;
                case "5": if (Trainer.handleDeleteTrainer(sc, trainersList, membersList)) saveData(); break;
                case "6": return; 
                default: System.out.println("\n\t\t\t\tWrong Choice! Select choice from (1-6)");
            }
        }
    }
    
    private void machineMenu() throws IOException {
        while(true){
            System.out.println("\n\t\t\t\t\t--- Machine Options ---");
            System.out.println("1- Details of a Machine");
            System.out.println("2- View All Machines");
            System.out.println("3- Add new Machine");
            System.out.println("4- Delete Machine");
            System.out.println("5- Back to Main Menu");
            System.out.print("Enter choice (1-5): ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1": Machine.handleDisplaySingleMachineDetails(sc, machinesList); break;
                case "2": Machine.viewAllMachines(machinesList); break;
                case "3": if (Machine.handleAddNewMachine(sc, machinesList)) saveData(); break;
                case "4": if (Machine.handleDeleteMachine(sc, machinesList)) saveData(); break;
                case "5": return;
                default: System.out.println("\n\t\t\t\tWrong Choice! Choice should be from (1-5)");
            }
        }
    }
    
    public Member findMemberByRegNo(String regNo) { 
        for (Member member : membersList) {
            if (member != null && member.getRegNo() != null && member.getRegNo().equals(regNo)) {
                return member;
            }
        }
        return null;
    }
    
    public Trainer findTrainerByRegNo(String regNo) { 
        for (Trainer trainer : trainersList) {
            if (trainer != null && trainer.getRegNo() != null && trainer.getRegNo().equals(regNo)) {
                return trainer;
            }
        }
        return null;
    }

    private Machine findMachineBySerialNo(String serialNo) {
        for (Machine machine : machinesList) {
            if (machine != null && machine.getSerialNo() != null && machine.getSerialNo().equals(serialNo)) {
                return machine;
            }
        }
        return null;
    }
    
    private void bookingMenu() throws IOException {
        while(true)	{
            System.out.println("\n\n\t\t\t\t\t--- Booking Options ---");
            System.out.println("_________________________________________________________________________________________________________");
            System.out.println();
            System.out.println("Note:\n  Before You Start Booking For New Day. Please reset the Booking Information of Previous days (Option 6)\n");
            System.out.println("_________________________________________________________________________________________________________\n\n");
            System.out.println("1. Book a machine ");
            System.out.println("2. Cancel Booking ");
            System.out.println("3. Member's Booking Details");
            System.out.println("4. All Morning Time Reservations ");
            System.out.println("5. All Evening Time Reservations ");
            System.out.println("6. Reset Reservations for a Session");
            System.out.println("7. Back to Main Menu ");
            System.out.print("\nEnter choice from(1-7): ");
            String choice = sc.nextLine();
            while(!choice.matches("[1-7]"))	{
                System.out.println("\n\t\t\t\tWrong Choice! Select choice from (1-7)\n");
                System.out.print("Enter Choice (1-7): ");
                choice = sc.nextLine();
            }
            switch(choice) {
                case "1": bookMachineFlow(); break;
                case "2": cancelBookingFlow(); break;
                case "3": memberBookingDetailsFlow(); break;
                case "4": allMorningBookingsFlow(); break;
                case "5": allEveningBookingsFlow(); break;
                case "6": resetReservationsFlow(); break;
                case "7": return;
            }
        }
    }

    private void bookMachineFlow() throws IOException {
        System.out.println("_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t\tMachine Reservation");
        System.out.print("Enter the Member's Registration Number (or 'V' to view members, 'Y' for Booking Menu): ");
        Member member = null;
        while(true) {
            String memberRegNoInput = sc.nextLine();
            if (memberRegNoInput.equalsIgnoreCase("V")) {
                Member.viewAllMembers(membersList);
                System.out.print("Enter Member's RegNo (or 'Y' for Booking Menu): ");
                continue;
            }
            if (memberRegNoInput.equalsIgnoreCase("Y")) return;

            String validatedRegNo = ValidationUtils.validateRegNoFormat(memberRegNoInput, sc, "Member");
            if ("Y_EXIT".equals(validatedRegNo)) return; 

            member = findMemberByRegNo(validatedRegNo);
            if (member != null && !"null".equals(member.getRegNo())) break;
            System.out.print("\n\t\t\t\tMember not Found. Please Try Again or Enter 'Y' for Booking Menu, 'V' to view members: ");
        }
        
        String session = member.getWorkoutSession();
        System.out.println("\n\n\n==> Member: " + member.getFirstName() + " " + member.getLastName() + " is eligible for " + session + " session.");

        boolean continueBooking = true;
        while(continueBooking) {
            int currentBookingsCount = 0;
            for (Machine m : machinesList) {
                if (m.isBookedByMember(member.getRegNo(), session)) currentBookingsCount++;
            }

            if (currentBookingsCount >= 4) {
                System.out.println("\nWe apologise, but your " + session + " booking limit (4 machines) has been reached.");
                break;
            }

            System.out.println("\n\t\t\t  Available Machines for " + session + " Session\n");
            System.out.println("Serial No      Machine Name\t\t\t\t\tAvailability\n");
            boolean machinesAvailableToBook = false;
            for (Machine m : machinesList) {
                if (m == null || "null".equals(m.getSerialNo())) continue;
                if (m.isBookedByMember(member.getRegNo(), session)) {
                     System.out.printf("-> %s  |  %-40s You have already booked this machine.\n", m.getSerialNo(), m.getName());
                } else {
                    int openSlots = m.getAvailableSlots(session);
                    if (openSlots > 0) {
                        System.out.printf("-> %s  |  %-40s (%d slot(s) available)\n", m.getSerialNo(), m.getName(), openSlots);
                        machinesAvailableToBook = true;
                    } else {
                        System.out.printf("-> %s  |  %-40s Fully Booked for this session.\n", m.getSerialNo(), m.getName());
                    }
                }
            }
            
            if (!machinesAvailableToBook && currentBookingsCount == 0) { 
                 System.out.println("No machines currently available for booking in this session.");
                 break;
            }
             if (!machinesAvailableToBook && currentBookingsCount > 0 && currentBookingsCount <4 ) { 
                 System.out.println("No *new* machines currently available for you to book in this session (you may have already booked all available ones).");
             }


            System.out.print("\nEnter Serial number of machine you want to book (or 'Y' for Booking Menu): ");
            String machineSerial = ValidationUtils.validateRegNoFormat(sc.nextLine(), sc, "Machine Serial");
            if ("Y_EXIT".equals(machineSerial)) break;

            Machine targetMachine = findMachineBySerialNo(machineSerial);
            if (targetMachine == null || "null".equals(targetMachine.getSerialNo())) {
                System.out.println("\n\t\tMachine with SerialNo " + machineSerial + " not found.");
                continue;
            }

            if (targetMachine.isBookedByMember(member.getRegNo(), session)) {
                 System.out.println("\n\t\t\tSorry, you've already reserved this machine. Select a different one.");
                 continue;
            }

            if (targetMachine.bookSlot(member.getRegNo(), session)) {
                System.out.println("\n\t\t  Machine " + targetMachine.getName() + " Booked Successfully by " + member.getFirstName() + " " + member.getLastName());
                saveData();
            } else {
                System.out.println("\n\t\t\tSadly, the machine " + targetMachine.getName() + " is completely booked for this session or could not be booked.");
            }

            System.out.print("\nWant to book another machine? (Y/N): ");
            String bookAnother = sc.nextLine().toUpperCase();
            if (!bookAnother.equals("Y")) {
                continueBooking = false;
            }
        }
         System.out.println("_________________________________________________________________________________________________________");
    }

    private void cancelBookingFlow() throws IOException {
        System.out.println("\n\n_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t\tMachine Booking Cancellation");
        System.out.print("\nEnter the Member's Registration Number (or 'V' to view members, 'Y' for Booking Menu): ");
        Member member = null;
        while(true) {
            String memberRegNoInput = sc.nextLine();
            if (memberRegNoInput.equalsIgnoreCase("V")) {
                Member.viewAllMembers(membersList);
                System.out.print("Enter Member's RegNo (or 'Y' for Booking Menu): ");
                continue;
            }
             if (memberRegNoInput.equalsIgnoreCase("Y")) return;

            String validatedRegNo = ValidationUtils.validateRegNoFormat(memberRegNoInput, sc, "Member");
            if ("Y_EXIT".equals(validatedRegNo)) return;

            member = findMemberByRegNo(validatedRegNo);
            if (member != null && !"null".equals(member.getRegNo())) break;
            System.out.print("\n\t\t\t\tMember not Found. Please Try Again or Enter 'Y' for Booking Menu, 'V' to view members: ");
        }

        String session = member.getWorkoutSession();
        System.out.println("\n\n==> Member: " + member.getFirstName() + " " + member.getLastName() + " (" + session + " session)");

        boolean continueCancelling = true;
        while(continueCancelling) {
            System.out.println("\n\t\t\t\t\t**Your " + session + " Bookings**");
            System.out.println(" Serial No   \t\tMachines Name\n");
            System.out.println("_________________________________________________________________________________________________________");
            List<Machine> bookedByMemberThisSession = new ArrayList<>();
            for (Machine m : machinesList) {
                if (m != null && !"null".equals(m.getSerialNo()) && m.isBookedByMember(member.getRegNo(), session)) {
                    System.out.println("> "+m.getSerialNo() + "        |\t\t" + m.getName());
                    bookedByMemberThisSession.add(m);
                }
            }

            if (bookedByMemberThisSession.isEmpty()) {
                System.out.println("> No bookings found for you in this session.");
                break;
            }
            System.out.println("_________________________________________________________________________________________________________");

            System.out.print("Enter Serial number of machine to cancel reservation (or 'Y' for Booking Menu): ");
            String machineSerialToCancel = ValidationUtils.validateRegNoFormat(sc.nextLine(), sc, "Machine Serial");
            if ("Y_EXIT".equals(machineSerialToCancel)) break;

            Machine targetMachine = findMachineBySerialNo(machineSerialToCancel);
            
            if (targetMachine != null && bookedByMemberThisSession.contains(targetMachine)) { 
                 System.out.print("\nCancel reservation for " + targetMachine.getName() + "? (Y/N): ");
                 String confirmCancel = sc.nextLine().toUpperCase();
                 if (confirmCancel.equals("Y")) {
                    if (targetMachine.cancelSlot(member.getRegNo(), session)) {
                        System.out.println("\n\n\t\t\t Successful cancellation of the reservation for " + targetMachine.getName());
                        saveData();
                    } else {
                        System.out.println("\n\t\t\tCould not cancel booking (e.g., booking not found for this member on this machine).");
                    }
                 } else {
                     System.out.println("Cancellation aborted by user.");
                 }
            } else {
                System.out.println("\n\t\tMachine with SerialNo " + machineSerialToCancel + " not found among your bookings or invalid serial.");
            }
            
            System.out.print("\nWant to cancel another reservation? (Y/N): ");
            if (!sc.nextLine().equalsIgnoreCase("Y")) {
                continueCancelling = false;
            }
        }
        System.out.println("_________________________________________________________________________________________________________");
    }

    private void memberBookingDetailsFlow() throws IOException {
        System.out.println("\n\n_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t\tMachine Reservation Details for a Member\n");
        System.out.print("Enter the Member's Registration Number (or 'Y' for Booking Menu): ");
        String memberRegNoInput = ValidationUtils.validateRegNoFormat(sc.nextLine(), sc, "Member");
        if ("Y_EXIT".equals(memberRegNoInput)) return;

        Member member = findMemberByRegNo(memberRegNoInput);
        if (member == null || "null".equals(member.getRegNo())) {
            System.out.print("\n\t\t\t\tMember not Found.\n");
            return;
        }
        System.out.println("\nMember : " + member.getFirstName() + " " + member.getLastName() + " (Session: " + member.getWorkoutSession() + ")");

        System.out.println("\n\t\t\t\t\t*******************");
        System.out.println("\t\t\t\t\t**Morning Bookings**");
        System.out.println("\t\t\t\t\t*******************\n");
        System.out.println(" Serial No   \t\tMachine Name");
        System.out.println("_________________________________________________________________________________________________________");
        int morningBookingsCount = 0;
        for (Machine m : machinesList) {
            if(m != null && !"null".equals(m.getSerialNo()) && m.isBookedByMember(member.getRegNo(), "Morning")) {
                System.out.println("> "+m.getSerialNo() + "        |\t\t" + m.getName());
                morningBookingsCount++;
            }
        }
        if (morningBookingsCount == 0) System.out.println("> No Morning Bookings.........");
        System.out.println("_________________________________________________________________________________________________________");

        System.out.println("\n\t\t\t\t\t*******************");
        System.out.println("\t\t\t\t\t**Evening Bookings**");
        System.out.println("\t\t\t\t\t*******************\n");
        System.out.println(" Serial No   \t\tMachine Name");
        System.out.println("_________________________________________________________________________________________________________");
        int eveningBookingsCount = 0;
        for (Machine m : machinesList) {
             if(m != null && !"null".equals(m.getSerialNo()) && m.isBookedByMember(member.getRegNo(), "Evening")) {
                System.out.println("> "+m.getSerialNo() + "        |\t\t" + m.getName());
                eveningBookingsCount++;
            }
        }
        if (eveningBookingsCount == 0) System.out.println("> No Evening Bookings.........");
        System.out.println("_________________________________________________________________________________________________________");
    }

    private void allMorningBookingsFlow() {
        System.out.println("_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t    All Morning Machine Reservation Details");
        System.out.println("\n\t\t\t\t\t*******************");
        System.out.println("\t\t\t\t\t**Morning Bookings**");
        System.out.println("\t\t\t\t\t*******************\n");
        System.out.println(" Machine Name         \t\t\t\tReserved By (Member Name)\tRegNo");
        System.out.println("_________________________________________________________________________________________________________");
        int totalMorningBookings = 0;
        for (Machine machine : machinesList) {
            if (machine == null || "null".equals(machine.getSerialNo())) continue;
            for (String memberRegNo : machine.getMorningBookings()) {
                if (memberRegNo != null && !"null".equals(memberRegNo)) {
                    Member member = findMemberByRegNo(memberRegNo);
                    String memberName = (member != null && !"null".equals(member.getRegNo())) ? (member.getFirstName() + " " + member.getLastName()) : "N/A (Member not found)";
                    System.out.printf("-> %-20s \t |\t\t %-25s %s\n", machine.getName(), memberName, memberRegNo);
                    totalMorningBookings++;
                }
            }
        }
        if (totalMorningBookings == 0) System.out.println("> No Morning Bookings.........");
        System.out.println("_________________________________________________________________________________________________________");
    }

    private void allEveningBookingsFlow() {
        System.out.println("_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t    All Evening Machine Reservation Details");
        System.out.println("\n\t\t\t\t\t*******************");
        System.out.println("\t\t\t\t\t**Evening Bookings**");
        System.out.println("\t\t\t\t\t*******************\n");
        System.out.println(" Machine Name         \t\t\t\tReserved By (Member Name)\tRegNo");
        System.out.println("_________________________________________________________________________________________________________");
        int totalEveningBookings = 0;
        for (Machine machine : machinesList) {
            if (machine == null || "null".equals(machine.getSerialNo())) continue;
            for (String memberRegNo : machine.getEveningBookings()) {
                if (memberRegNo != null && !"null".equals(memberRegNo)) {
                    Member member = findMemberByRegNo(memberRegNo);
                    String memberName = (member != null && !"null".equals(member.getRegNo())) ? (member.getFirstName() + " " + member.getLastName()) : "N/A (Member not found)";
                    System.out.printf("-> %-20s \t |\t\t %-25s %s\n", machine.getName(), memberName, memberRegNo);
                    totalEveningBookings++;
                }
            }
        }
        if (totalEveningBookings == 0) System.out.println("> No Evening Bookings.........");
        System.out.println("_________________________________________________________________________________________________________");
    }
    
    private void resetReservationsFlow() throws IOException {
        System.out.println("\n\n\t\t\t\t\t**********************");
        System.out.println("\t\t\t\t\t**Reset Reservations**");
        System.out.println("\t\t\t\t\t**********************");
        System.out.println("_________________________________________________________________________________________________________\n");
        System.out.println("Which Reservations would you like to Reset?");
        System.out.println("1. Morning Session Bookings");
        System.out.println("2. Evening Session Bookings");
        System.out.println("3. Both Morning and Evening Bookings");
        System.out.println("0. Back to Booking Menu");
        System.out.print("\nEnter Your Choice: ");
        String choice = sc.nextLine();
        while(!choice.matches("[0-3]")) {
            System.out.print("\n\t\t\t\tInvalid Choice.... \nPlease Try Again: ");	choice = sc.nextLine();
        }

        if (choice.equals("0")) return;

        String sessionToResetDesc = "";
        String sessionParam = "";

        if (choice.equals("1")) { sessionToResetDesc = "Morning"; sessionParam = "Morning"; }
        else if (choice.equals("2")) { sessionToResetDesc = "Evening"; sessionParam = "Evening"; }
        else { sessionToResetDesc = "Both Morning and Evening"; sessionParam = "Both"; }
        
        System.out.println("\nDo you want to remove all of The " + sessionToResetDesc + " Reservation details? (Y/N)");
        System.out.print("Enter Your Choice: ");
        String confirm = sc.nextLine().toUpperCase();
        while(!confirm.equals("Y") && !confirm.equals("N")) {
            System.out.print("\n\t\t\t\tInvalid Choice.... \nPlease Try Again (Y/N): ");	confirm = sc.nextLine();
        }

        if (confirm.equals("N")) {
            System.out.println("Reset cancelled.");
            return;
        }

        for (Machine machine : machinesList) {
            if (machine != null) {
                machine.resetBookingsForSession(sessionParam);
            }
        }
        saveData();
        System.out.println("\n_________________________________________________________________________________________________________");
        System.out.println("\t\t\t\t    " + sessionToResetDesc + " Reservations have been reset.");
        System.out.println("---------------------------------------------------------------------------------------------------------\n\n");
    }


    public static void main(String[] args) {
        GymManagementSystem gms = new GymManagementSystem();
        gms.displayWelcomeInterface();
        try {
            gms.login();
        } catch (IOException e) {
            System.err.println("An I/O error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            gms.sc.close(); 
        }
    }
}
