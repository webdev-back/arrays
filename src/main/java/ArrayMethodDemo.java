import java.util.Scanner;

public class ArrayMethodDemo {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        // int[] numbers = createIntArray();
        int[] numbers = {5, 6, 7, 8, 9, 10, 11, 12, 13, 14};
        // int[] numbers = {13, 14, 15, 16, 17, 18, 19, 20, 21, 22};

        do {
            showMenu();
            System.out.print("Enter your choice or 999 to quit >> ");
            choice = scanner.nextInt();
            getYourChoice(choice, numbers);

        } while (choice != 999);
    }

    public static void getYourChoice(int choice, int[] nums) {
        switch (choice) {
            case 1 -> displayAllIntegers(nums);
            case 2 -> displayAllIntegersReversed(nums);
            case 3 -> displaySum(nums);
            case 4 -> displayAllValuesLess12(nums);
            case 5 -> displayAllValuesHigherAverage(nums);
            default -> System.out.println("Wrong choice\n");
        };
    }

    private static void displayAllValuesHigherAverage(int[] nums) {
        double average = getSum(nums) / (double) nums.length;
        for (int num : nums) {
            if (num > average) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }

    private static void displayAllValuesLess12(int[] nums) {
        int mainValue = 12;
        int count = 0;
        for (int num : nums) {
            if (num < mainValue) {
                System.out.print(num + " ");
                count++;
            }
        }
        System.out.println();
        if (count <= 0) {
            System.out.println("None are less than 12");
        }
    }

    private static void displaySum(int[] nums) {
        System.out.println("The sum is " + getSum(nums));
    }

    private static int getSum(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return sum;
    }

    private static void displayAllIntegersReversed(int[] nums) {
        for (int i = nums.length - 1; i >= 0; i--) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }

    private static void displayAllIntegers(int[] nums) {
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void showMenu() {
        System.out.println("Menu:");
        System.out.println("1. Display all integers");
        System.out.println("2. Display all integers in reverse order");
        System.out.println("3. Display sum of integers");
        System.out.println("4. Display all values less than 12");
        System.out.println("5. Display all values that are higher than the average value");
        System.out.println();
    }

    public static int[] createIntArray() {
        Scanner scanner = new Scanner(System.in);
        int[] nums = new int[10];
        System.out.println("Enter 10 integers:");

        for (int i = 0; i < nums.length; i++) {
            System.out.print("Enter a number  >> ");
            nums[i] = scanner.nextInt();
        }
        return nums;
    }
}
