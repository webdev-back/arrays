import java.util.Scanner;

public class SalespersonDatabase {
    public static Scanner scanner = new Scanner(System.in);
    private static int id;
    private static double sales;

    static void main(String[] args) {
        Salesperson[] salespeople = new Salesperson[2];


        int choice;

        do {
            showMenu();
            System.out.print("Enter your choice or 9999 to quit >> ");
            choice = scanner.nextInt();
            getChoice(choice, salespeople);

        } while (choice != 9999);
    }

    private static void getChoice(int choice, Salesperson[] salesperson) {
        switch (choice) {
            case 1 -> addRecord(salesperson);
            //case 2 -> deleteRecord(salesperson);
            //case 3 -> changeRecord(salesperson);
            default -> System.out.println("Wrong choice. Try again");
        }
    }

    private static void addRecord(Salesperson[] salespeople) {
        if (isFull) {
            System.out.println("Database is full");
        } else {

        }
    }

    private static void showMenu() {
        System.out.println("Menu:");
        System.out.println("1. Add a record");
        System.out.println("2. Delete a record");
        System.out.println("3. Change a record");
    }
}
