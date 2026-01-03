import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Library {
    private String name;

    private ArrayList<LibraryItem> items;
    private ArrayList<LibraryUser> users;

    public Library(String name){
        this.name = name;
        this.items = new ArrayList<>();
        this.users = new ArrayList<>();
    }

    public String getName(){return name;}
    public void setName(String name){this.name = name;}

    public void addItem(LibraryItem item){items.add(item);}
    public void addUser(LibraryUser user){users.add(user);}

    public void printAllItems(){
        System.out.println("All items in the library:");
        for(LibraryItem item : items){
            System.out.println(" " + item);
        }
    }
    public LibraryItem findByTitle(String title){
        for(LibraryItem item : items){
            if(item.getTitle().equalsIgnoreCase(title)){
                return item;
            }
        }
        return null;
    }

    public ArrayList<LibraryItem> filterAvailableItems(){
        ArrayList<LibraryItem> result = new ArrayList<>();
        for (LibraryItem item: items){
            if(item.isAvailable()){
                result.add(item);
            }
        }
        return result;
    }

    public void sortItemsByTitle(){
        Collections.sort(items, Comparator.comparing(LibraryItem::getTitle, String.CASE_INSENSITIVE_ORDER));
    }

    public void takeItem(LibraryItem item, LibraryUser user){
        if(item.isTaken()) {
            System.out.println("Sorry, '" + item.getTitle() + "' is already taken");
        } else {
            item.setTaken(true);
            System.out.println(user.getName() + " took '" + item.getTitle() + "'");
        }
    }

    public void returnItem(LibraryItem item, LibraryUser user){
        if(!item.isTaken()){
            System.out.println("This item is already in the library");
        } else {
            item.setTaken(false);
            System.out.println(user.getName() + " returned " + item.getTitle());
        }
    }
}