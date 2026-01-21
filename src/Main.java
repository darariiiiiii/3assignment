import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DatabaseManager db = new DatabaseManager();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n charity management system");
            System.out.println("1. add donor");
            System.out.println("2. show all donors");
            System.out.println("3. show all donors sorted by ID DESC");
            System.out.println("4. update donor email");
            System.out.println("5. delete donor");
            System.out.println("6. exit");
            System.out.print("choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("enter email: ");
                    String email = scanner.nextLine();
                    System.out.print("is anonymous? (true/false): ");
                    boolean isAnon = scanner.nextBoolean();
                    db.insertDonor(new Donor(0, name, email, isAnon));
                    break;

                case 2:
                    System.out.println("\n all Donors");
                    displayDonors(db.getAllDonors());
                    break;

                case 3:
                    System.out.println("\n donors sorted by ID DESC");
                    displayDonors(db.getAllDonorsSorted());
                    break;

                case 4:
                    System.out.print("enter donor ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("enter new email: ");
                    String newEmail = scanner.nextLine();
                    db.updateDonorEmail(updateId, newEmail);
                    break;

                case 5:
                    System.out.print("enter donor ID to delete: ");
                    int deleteId = scanner.nextInt();
                    db.deleteDonor(deleteId);
                    break;
                case 6:
                    System.out.println("exiting");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("invalid choice. Try again.");
            }
        }
    }
    private static void displayDonors(List<Donor> donors) {
        if (donors.isEmpty()) {
            System.out.println("no records found in database.");
        } else {
            for (Donor d : donors) {
                d.printInfo();
                System.out.println("-----------------");
            }
        }
    }
}