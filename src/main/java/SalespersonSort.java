import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class SalespersonSort {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Salesperson person1 = new Salesperson(5, 200);
        Salesperson person2 = new Salesperson(1, 300);
        Salesperson person3 = new Salesperson(3, 1100);
        Salesperson person4 = new Salesperson(8, 20);
        Salesperson person5 = new Salesperson(11, 111);
        Salesperson person6 = new Salesperson(9, 212);
        Salesperson person7 = new Salesperson(4, 7000);

        Salesperson[] people = {person1, person2, person3, person4, person5, person6, person7};

        System.out.println("Choose your sort order:");
        System.out.println("1. id");
        System.out.println("2. sales value");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1 -> idSort(people);
            case 2 -> salesSort(people);
            default -> System.out.println("Wrong choice");
        }
    }

    private static void salesSort(Salesperson[] people) {
        for (int i = 0; i < people.length - 1; i++) {
            for (int j = i + 1; j < people.length; j++) {
                Salesperson temp;
                if (people[i].getAnnualSalesAmount() > people[j].getAnnualSalesAmount()) {
                    temp = people[i];
                    people[i] = people[j];
                    people[j] = temp;
                }
            }
        }
        display(people);
    }

//    private static void salesSort(Salesperson[] people) {
//        Arrays.sort(people, Comparator.comparing(Salesperson::getAnnualSalesAmount));
//        display(people);
//    }

    private static void idSort(Salesperson[] people) {
        Arrays.sort(people, Comparator.comparing(Salesperson::getId));
        display(people);
    }

    private static void display(Salesperson[] people) {
        for (Salesperson person : people) {
            System.out.println("id: " + person.getId() + ", sales values: " + person.getAnnualSalesAmount());
        }
    }
}
