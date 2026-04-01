import java.util.Scanner;

public class AdminPanel {
    private Scanner scanner;
    private UserService userService; 

    public AdminPanel() {
        this.scanner = new Scanner(System.in);
        this.userService = new UserService(); 
    }

    private void displayMenu() {
        System.out.println("\n=== Admin Panel ===");
        System.out.println("1. Demo the Bike Rental System");
        System.out.println("2. Manage Users (Add/Remove/Update)");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    void takeUserInput() {
        int choice;
        do {
            displayMenu();
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:

                BikeRental bikeRental = new BikeRental();
                    bikeRental.simulateApplicationInput();
                    break;
                case 2:
                    userManagementOptions();
                    break;
                case 3:
                    System.out.println("Exiting Admin Panel...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);
        scanner.close();
    }

    private void userManagementOptions() {
        System.out.println("\n=== User Management ===");
        System.out.println("1. Add User");
        System.out.println("2. Remove User");
        System.out.println("3. Update User");
        System.out.print("Enter your choice: ");
        
        int userChoice = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter user email: ");
        String email = scanner.nextLine();

       
        switch (userChoice) {
            case 1:
                userService.addUser(email); 
                break;
            case 2:
                userService.removeUser(email); 
                break;
            case 3:
                userService.updateUser(email); 
                break;
            default:
                System.out.println("Invalid user management choice.");
        }
    }

    public static void main(String[] args) {
    
        AdminPanel adminPanel = new AdminPanel();
        adminPanel.takeUserInput();
    }
}

class UserService {
    public void addUser(String email) {
        System.out.println("User " + email + " added successfully.");
    }

    public void removeUser(String email) {
        System.out.println("User " + email + " removed successfully.");
    }

    public void updateUser(String email) {
        System.out.println("User " + email + " updated successfully.");
    }
}

class BikeRental {
    public void simulateApplicationInput() {
        System.out.println("Running Bike Rental Demo...");
    }
}