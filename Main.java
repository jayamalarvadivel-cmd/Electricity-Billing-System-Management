import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Customer customer = null;
        ElectricityBill eb = new ElectricityBill();

        int choice;

        do {
            System.out.println("\n===== ELECTRICITY BILLING SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Calculate Electricity Bill");
            System.out.println("3. Display Customer Details");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();

                    System.out.print("Enter Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Units Consumed: ");
                    int units = sc.nextInt();

                    customer = new Customer(id, name, units);

                    System.out.println("Customer Added Successfully!");
                    break;

                case 2:
                    if (customer != null) {
                        double bill = eb.calculateBill(customer.unitsConsumed);
                        System.out.println("Total Electricity Bill: Rs." + bill);
                    } else {
                        System.out.println("Please add customer first!");
                    }
                    break;

                case 3:
                    if (customer != null) {
                        customer.displayCustomer();
                    } else {
                        System.out.println("No customer found!");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
