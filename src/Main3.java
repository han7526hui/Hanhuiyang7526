public class Main3 {
    public static void main(String[] args) {
       System.out.println("=== E-Bike Rental System (Refactored Version) ===");
    System.out.println("Starting program...\n");
    
    AdminPanel adminPanel = new AdminPanel();
    adminPanel.takeUserInput();
    
    System.out.println("\nProgram exited normally.");
}
}
