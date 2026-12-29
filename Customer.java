public class Customer {
    int customerId;
    String customerName;
    int unitsConsumed;

    public Customer(int id, String name, int units) {
        customerId = id;
        customerName = name;
        unitsConsumed = units;
    }

    public void displayCustomer() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Units Consumed: " + unitsConsumed);
    }
}
