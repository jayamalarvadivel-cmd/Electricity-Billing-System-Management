import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ELECTRICITY BILLING SYSTEM =====");

        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        Customer customer = new Customer(id, name, units);

        ElectricityBill eb = new ElectricityBill();

        double totalBill = eb.calculateBill(units);

        System.out.println("\n===== CUSTOMER BILL =====");

        customer.displayCustomer();

        System.out.println("Total Electricity Bill: Rs." + totalBill);

        System.out.println("==========================");

        sc.close();
    }
}
