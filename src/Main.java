import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        DB db = new DB();
        db.createTable();

        System.out.println("--- 1. ADDING ITEMS (CREATE) ---");
        try { db.addItem(new Book(1, "Clean Code", "Robert Martin")); } catch (Exception e) {}
        try { db.addItem(new Book(2, "The Pragmatic Programmer", "Andrew Hunt")); } catch (Exception e) {}
        try { db.addItem(new Magazine(101, "National Geographic", 202)); } catch (Exception e) {}
        try { db.addItem(new Magazine(102, "TIME Magazine", 55)); } catch (Exception e) {}

        System.out.println("\n--- 2. READING ITEMS (READ) ---");
        ArrayList<LibraryItem> items = db.getAllItems();
        for (LibraryItem item : items) {
            System.out.println(item);
        }

        System.out.println("\n--- 3. MODIFYING STATUS (UPDATE) ---");
        System.out.println("Updating ID 1 to 'Taken'...");
        db.updateStatus(1, true);

        System.out.println("\n--- 4. REMOVING ITEM (DELETE) ---");
        System.out.println("Deleting ID 102...");
        db.deleteItem(102);

        System.out.println("\n--- 5. FINAL CHECK ---");
        items = db.getAllItems();
        for (LibraryItem item : items) {
            System.out.println(item);
        }
    }
}