import java.util.Arrays;

public class DemoSalesperson {
    static void main(String[] args) {
        Salesperson[] salesPeople = new Salesperson[10];
        int id = 111;
        double price = 25000;
        for (int i = 0; i < salesPeople.length; i++) {
            salesPeople[i] = new Salesperson(id, price);
            id++;
            price += 5000;
        }

        displayData(salesPeople);
    }

    public static void displayData(Salesperson[] people) {
        for (int i = 0; i < people.length; i++) {
            System.out.println("Sales person " + (i + 1) + ":");
            System.out.println("id: " + people[i].getId() + ", annual sales amount: " + people[i].getAnnualSalesAmount());
        }
    }
}
