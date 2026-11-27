
import java.util.Scanner;

public class EventRegistration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("   CAMPUS EVENT REGISTRATION");
        System.out.println("================================");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student ID: ");
        String studentId = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.println("\nAvailable Events:");
        System.out.println("1. CodeFest");
        System.out.println("2. Cultural Night");
        System.out.println("3. Sports Championship");
        System.out.println("4. Hackathon");

        System.out.print("\nSelect Event (1-4): ");
        int choice = sc.nextInt();

        String event = "";

        switch (choice) {
            case 1:
                event = "CodeFest";
                break;

            case 2:
                event = "Cultural Night";
                break;

            case 3:
                event = "Sports Championship";
                break;

            case 4:
                event = "Hackathon";
                break;

            default:
                System.out.println("Invalid Event Selection!");
                sc.close();
                return;
        }

        System.out.println("\n================================");
        System.out.println("   REGISTRATION SUCCESSFUL");
        System.out.println("================================");

        System.out.println("Student Name: " + name);
        System.out.println("Student ID: " + studentId);
        System.out.println("Email: " + email);
        System.out.println("Department: " + department);
        System.out.println("Selected Event: " + event);

        System.out.println("\nThank you for registering!");

        sc.close();
    }
}
