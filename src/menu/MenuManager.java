package menu;

import InvalidinputException.InvalidInputException;
import database.MemberDAO;
import model.*;
import java.util.Scanner;

public class MenuManager implements Menu {
    private Scanner sc = new Scanner(System.in);
    private Gym gym = new Gym("Basic Gym", "City Center", 0, 0);
    private MemberDAO memberDAO = new MemberDAO();

    @Override
    public void displayMenu() {
        System.out.println("\n=== GYM MANAGEMENT SYSTEM ===");
        System.out.println("1. Add Member");
        System.out.println("2. Add Trainer");
        System.out.println("3. View All Members");
        System.out.println("4. Update Member");
        System.out.println("5. Delete Member");
        System.out.println("6. Search Member by Name");
        System.out.println("7. Search by Fee Range");
        System.out.println("8. Search by Minimum Fee");
        System.out.println("9. View Gym Statistics");
        System.out.println("10. Polymorphism Demo");
        System.out.println("11. Exit");
    }

    @Override
    public void run() {
        int choice = 0;
        while (choice != 11) {
            try {
                displayMenu();
                System.out.print("Enter choice: ");
                choice = Integer.parseInt(sc.nextLine());
                if (choice == 1) addMember();
                else if (choice == 2) addTrainer();
                else if (choice == 3) viewAllMembers();
                else if (choice == 4) updateMember();
                else if (choice == 5) deleteMember();
                else if (choice == 6) searchByName();
                else if (choice == 7) searchByFeeRange();
                else if (choice == 8) searchByMinFee();
                else if (choice == 9) viewGymStats();
                else if (choice == 10) polymorphismDemo();
                else if (choice == 11) System.out.println("Exiting...");
                else throw new Exception("Invalid menu choice");
            } catch (NumberFormatException e) {
                System.out.println("Error: Only numbers are accepted");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void addMember() {
        System.out.print("Enter ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Fee: ");
        double fee = Double.parseDouble(sc.nextLine());

        Member member = new Member(id, name, age, fee);
        if (memberDAO.insertMember(member)) {
            System.out.println("Member added successfully!");
            gym.addMember();
        } else {
            System.out.println("Failed to add member!");
        }
    }

    private void addTrainer() {
        System.out.print("Enter ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Specialization: ");
        String sp = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = Double.parseDouble(sc.nextLine());

        Trainer trainer = new Trainer(id, name, sp, salary);
        System.out.println("Trainer added (in memory only)");
        gym.addTrainer();
    }

    private void viewAllMembers() {
        System.out.println("\n=== ALL MEMBERS ===");
        for (Member member : memberDAO.getAllMembers()) {
            System.out.println(member);
        }
    }

    private void updateMember() {
        System.out.print("Enter Member ID to update: ");
        int memberId = Integer.parseInt(sc.nextLine());

        Member existing = memberDAO.getMemberById(memberId);
        if (existing == null) {
            System.out.println("No member found with ID: " + memberId);
            return;
        }
        System.out.println("Current Info: " + existing);
        System.out.print("New Name [" + existing.getName() + "]: ");
        String newName = sc.nextLine();
        if (newName.trim().isEmpty()) newName = existing.getName();

        System.out.print("New Age [" + existing.getAge() + "]: ");
        String ageInput = sc.nextLine();
        int newAge = ageInput.trim().isEmpty() ? existing.getAge() : Integer.parseInt(ageInput);

        System.out.print("New Fee [" + existing.getFee() + "]: ");
        String feeInput = sc.nextLine();
        double newFee = feeInput.trim().isEmpty() ? existing.getFee() : Double.parseDouble(feeInput);

        Member updated = new Member(memberId, newName, newAge, newFee);
        if (memberDAO.updateMember(updated)) {
            System.out.println("Member updated successfully!");
        } else {
            System.out.println("Failed to update member!");
        }
    }

    private void deleteMember() {
        System.out.print("Enter Member ID to delete: ");
        int memberId = Integer.parseInt(sc.nextLine());

        Member member = memberDAO.getMemberById(memberId);
        if (member == null) {
            System.out.println("No member found with ID: " + memberId);
            return;
        }

        System.out.println("Member to delete: " + member);
        System.out.print("Are you sure? (yes/no): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            if (memberDAO.deleteMember(memberId)) {
                System.out.println("Member deleted successfully!");
                gym.addMember();
            } else {
                System.out.println("Failed to delete member!");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private void searchByName() {
        System.out.print("Enter name to search: ");
        String name = sc.nextLine();

        System.out.println("\n=== SEARCH RESULTS ===");
        for (Member member : memberDAO.searchByName(name)) {
            System.out.println(member);
        }
    }

    private void searchByFeeRange() {
        System.out.print("Enter minimum fee: ");
        double min = Double.parseDouble(sc.nextLine());
        System.out.print("Enter maximum fee: ");
        double max = Double.parseDouble(sc.nextLine());

        System.out.println("\n=== MEMBERS IN FEE RANGE ===");
        for (Member member : memberDAO.searchByFeeRange(min, max)) {
            System.out.println(member);
        }
    }

    private void searchByMinFee() {
        System.out.print("Enter minimum fee: ");
        double min = Double.parseDouble(sc.nextLine());

        System.out.println("\n=== MEMBERS WITH MINIMUM FEE ===");
        for (Member member : memberDAO.searchByMinFee(min)) {
            System.out.println(member);
        }
    }

    private void viewGymStats() {
        System.out.println(gym);
    }

    private void polymorphismDemo() {
        System.out.println("\n=== POLYMORPHISM DEMO ===");
        for (Member member : memberDAO.getAllMembers()) {
            member.work();
        }
    }
}