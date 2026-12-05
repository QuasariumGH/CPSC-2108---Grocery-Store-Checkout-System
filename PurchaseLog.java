import java.util.ArrayList;

public class PurchaseLog {

    // TODO: declare the field that stores your PurchaseItem records.
    // Decide: ArrayList<PurchaseItem> or LinkedList<PurchaseItem>?

    private ArrayList<PurchaseItem> items = new ArrayList<>();

    public void addItem(PurchaseItem item) { items.add(item); }

    public PurchaseItem findItemByName(String name) {

        for (PurchaseItem item : items) {
            if (item.getName().equalsIgnoreCase(name)) { return item; }
        }

        return null;

    }

    public void updatePrice(String name, double newPrice) {

        PurchaseItem item = findItemByName(name);

        if (item != null) { item.setPrice(newPrice); }

    }

    public void printDailyReport() {

        double revenue = 0;
        String bestSeller = "None";
        int highestCount = 0;

        for (PurchaseItem item : items) {

            revenue += item.getPrice();
            int count = 0;

            for (PurchaseItem other : items) {

                if (item.getName().equalsIgnoreCase(other.getName())) { count++; }

            }

            if (count > highestCount) { highestCount = count; bestSeller = item.getName(); }
        }

        System.out.println("\n===== DAILY PURCHASE REPORT =====");
        System.out.println("Total items scanned: " + items.size());
        System.out.printf("Total revenue: $%.2f%n", revenue);
        System.out.println("Best seller: " + bestSeller);
        System.out.println("=================================");
    }

    public int itemCount() { return items.size(); }
        
}
