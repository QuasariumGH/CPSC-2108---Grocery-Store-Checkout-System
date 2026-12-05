public class Main {
    public static void main(String[] args) {

        // ---- Sample data to load into the Purchase Log ----
        PurchaseItem[] sampleItems = {
            new PurchaseItem("Bread", 3.49),
            new PurchaseItem("Milk", 2.99),
            new PurchaseItem("Eggs", 4.29),
            new PurchaseItem("Coffee", 8.99),
            new PurchaseItem("Bananas", 1.29),
            new PurchaseItem("Cereal", 4.79),
            new PurchaseItem("Chicken Breast", 9.99),
            new PurchaseItem("Paper Towels", 6.49)
        };

        PurchaseLog log = new PurchaseLog();

        // TODO: write a loop that adds every item in sampleItems to log using addItem().
        for (PurchaseItem item : sampleItems) { log.addItem(item); }

        System.out.println("Purchase Log loaded with " + log.itemCount() + " items.");

        // Example test call - findItemByName. Do the same for every other required method.
        PurchaseItem found = log.findItemByName("Coffee");
        if (found != null) { System.out.println("Looked up 'Coffee', found: " + found.getName() + " $" + found.getPrice()); } 
        else { System.out.println("Coffee was not found."); }

        // TODO: test updatePrice() - update a price, then look it up again and print the new value.
        log.updatePrice("Coffee", 4.99);

        PurchaseItem updated = log.findItemByName("Coffee");
        if (updated != null) { System.out.println("Updated Coffee price: $" + updated.getPrice()); } 
        else { System.out.println("Coffee was not found."); }

        // TODO: test printDailyReport() - call it and confirm the totals look correct against sampleItems.

        log.printDailyReport();


        // ---- Sample data to load into the Checkout Line ----
        Customer[] sampleCustomers = {
            new Customer("Alvarez", 12),
            new Customer("Chen", 3),
            new Customer("Patel", 27),
            new Customer("O'Brien", 1)
        };

        CheckoutLine line = new CheckoutLine();

        // TODO: write a loop that adds every customer in sampleCustomers to line using addToBack().
        for (Customer customer : sampleCustomers) { line.addToBack(customer); }

        System.out.println("Checkout Line loaded, size = " + line.size());

        // Example test call - addToFront (O'Brien has 1 item, gets waved to the front).
        Customer express = new Customer("Nguyen", 1);
        System.out.println("Waving " + express.getName() + " to the front...");
        line.addToFront(express);

        // TODO: test removeFromFront() - remove and print who gets served first. Should it be Nguyen?
        Customer served = line.removeFromFront();
        if (served != null) { System.out.println("Customer served first: " + served.getName()); } 
        else { System.out.println("No customer was served."); }

        // TODO: test removeFromBack() - remove and print who leaves from the back of the line.
        Customer removed = line.removeFromBack();
        if (removed != null) {
        System.out.println("Customer removed from back: " + removed.getName()); } 
        else { System.out.println("No customer was removed."); }

        // TODO: after your test calls above, print line.size() again and confirm it changed correctly.
        System.out.println("Final Checkout Line size = " + line.size());

        // --- Purchase Log Performance Test ---  //

        PurchaseLog arrayLog = new PurchaseLog();
        PurchaseLogLinkedList linkedLog = new PurchaseLogLinkedList();

        // Add items to both lists
        for (int i = 0; i < 10000; i++) {

            PurchaseItem item = new PurchaseItem("Item" + i, 1.00);
            arrayLog.addItem(item);
            linkedLog.addItem(item);

        }

        // Test ArrayList
        long start = System.nanoTime();
        for (int i = 0; i < 1000; i++) { arrayLog.findItemByName("Item9999"); }
        long arrayTime = System.nanoTime() - start;

        // Test LinkedList
        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) { linkedLog.findItemByName("Item9999"); }
        long linkedTime = System.nanoTime() - start;

        // Display results
        System.out.println("\nPurchase Log Performance:");
        System.out.println("ArrayList: " + arrayTime + " nanoseconds");
        System.out.println("LinkedList: " + linkedTime + " nanoseconds");


        // --- Checkout Line Performance Test --- //

        CheckoutLine linkedLine = new CheckoutLine();
        CheckoutLineArrayList arrayLine = new CheckoutLineArrayList();

        // Add customers to both lines
        for (int i = 0; i < 10000; i++) {

            Customer customer = new Customer("Customer" + i, 1);
            linkedLine.addToBack(customer);
            arrayLine.addToBack(customer);

        }

        Customer newCustomer = new Customer("Express", 1);

        // Test LinkedList
        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) { linkedLine.addToFront(newCustomer); }
        linkedTime = System.nanoTime() - start;

        // Test ArrayList
        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) { arrayLine.addToFront(newCustomer);}
        arrayTime = System.nanoTime() - start;

        // Display results
        System.out.println("\nCheckout Line Performance:");
        System.out.println("LinkedList: " + linkedTime + " nanoseconds");
        System.out.println("ArrayList: " + arrayTime + " nanoseconds");


    }
}
