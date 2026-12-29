
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Customer> customers = new ArrayList<>();
        ElectricityBill eb = new ElectricityBill();

        int choice;

        do {

            System.out.println("\n===== ELECTRICITY BILLING SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Calculate Electricity Bill");
            System.out.println("3. Display All Customers");
            System.out.println("4. Exit");
            System.out.println("5. Update Payment Status");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    boolean exists = false;

                    for (Customer c : customers) {
                        if (c.customerId == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (id <= 0 || exists) {
                        System.out.println(
                            "Invalid or Duplicate Customer ID!");
                        break;
                    }

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    if (name.trim().isEmpty()) {
                        System.out.println("Name cannot be empty!");
                        break;
                    }

                    System.out.print("Enter Units Consumed: ");
                    int units = sc.nextInt();

                    if (units < 0) {
                        System.out.println(
                            "Units cannot be negative!");
                        break;
                    }

                    customers.add(
                        new Customer(id, name, units));

                    System.out.println(
                        "Customer Added Successfully!");

                    break;

                case 2:

                    System.out.print("Enter Customer ID: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Customer c : customers) {

                        if (c.customerId == searchId) {

                            double bill =
                                eb.calculateBill(c.unitsConsumed);

                            System.out.println(
                                "\n================================");
                            System.out.println(
                                "       ELECTRICITY BILL");
                            System.out.println(
                                "================================");

                            System.out.println(
                                "Customer ID   : " + c.customerId);
                            System.out.println(
                                "Customer Name : " + c.customerName);
                            System.out.println(
                                "Units Consumed: " + c.unitsConsumed);

                            System.out.println(
                                "--------------------------------");
                            System.out.println(
                                "Total Amount  : Rs." + bill);
                            System.out.println(
                                "Payment Status: " + c.paymentStatus);

                            System.out.println(
                                "================================");
                            System.out.println(
                                "       Thank You!");
                            System.out.println(
                                "================================");

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Customer Not Found!");
                    }

                    break;

                case 3:

                    if (customers.isEmpty()) {

                        System.out.println(
                            "No Customers Available!");

                    } else {

                        for (Customer c : customers) {
                            c.displayCustomer();
                            System.out.println("------------------");
                        }
                    }

                    break;

                case 4:

                    System.out.println(
                        "Thank you for using our system!");

                    break;

                case 5:

                    System.out.print("Enter Customer ID: ");
                    int paymentId = sc.nextInt();

                    boolean paymentFound = false;

                    for (Customer c : customers) {

                        if (c.customerId == paymentId) {

                            c.paymentStatus = "Paid";

                            System.out.println(
                                "Payment Updated Successfully!");

                            paymentFound = true;
                            break;
                        }
                    }

                    if (!paymentFound) {
                        System.out.println("Customer Not Found!");
                    }

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 4);

        sc.close();
    }
}
