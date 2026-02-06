import java.util.Scanner;
import student.StudentManagementSystem;
import bank.BankApp;
import library.LibrarySystem;
import online_shopping.ShoppingCartSystem;
import employee.PayrollSystem;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=================================");
            System.out.println("       ANYA SYSTEM LAUNCHER      ");
            System.out.println("=================================");
            System.out.println("1. Student Management System");
            System.out.println("2. Bank Application");
            System.out.println("3. Library Management System");
            System.out.println("4. Online Shopping System");
            System.out.println("5. Employee Payroll System");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    try {
                        StudentManagementSystem.main(new String[]{});
                    } catch (Exception e) {
                        System.out.println("Error running Student System: " + e.getMessage());
                    }
                    break;
                case "2":
                    try {
                        BankApp.main(new String[]{});
                    } catch (Exception e) {
                         System.out.println("Error running Bank App: " + e.getMessage());
                    }
                    break;
                case "3":
                    try {
                        LibrarySystem.main(new String[]{});
                    } catch (Exception e) {
                         System.out.println("Error running Library System: " + e.getMessage());
                    }
                    break;
                case "4":
                    try {
                        ShoppingCartSystem.main(new String[]{});
                    } catch (Exception e) {
                         System.out.println("Error running Shopping Cart System: " + e.getMessage());
                    }
                    break;
                case "5":
                    try {
                        PayrollSystem.main(new String[]{});
                    } catch (Exception e) {
                         System.out.println("Error running Payroll System: " + e.getMessage());
                    }
                    break;
                case "6":
                    System.out.println("Exiting Anya System. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
