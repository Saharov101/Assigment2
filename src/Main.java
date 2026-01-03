import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Library library = new Library("City Library");

        LibraryItem book1 = new Book(1, "Clean Code", "Robert Martin");
        LibraryItem book2 = new Book(2, "C++ Primer", "Stanley Lippman");
        LibraryItem mag1 = new Magazine(3, "National Geographic", 202);

        LibraryUser user1 = new LibraryUser("Madi", 101);
        LibraryUser user2 = new LibraryUser("Madiyar", 102);

        library.addItem(book1);
        library.addItem(book2);
        library.addItem(mag1);

        library.addUser(user1);
        library.addUser(user2);

        library.printAllItems();
        System.out.println();

        library.takeItem(book1, user1);
        library.takeItem(book1, user2);
        System.out.println();

        System.out.println("Searching for 'C++ Primer'");
        LibraryItem found = library.findByTitle("C++ Primer");
        System.out.println(found != null ? found : "Not found");
        System.out.println();

        System.out.println("Sorting items by title:");
        library.sortItemsByTitle();
        library.printAllItems();
        System.out.println();

        Book copyOfBook1 = new Book(1, "Clean Code", "Robert Martin");
        System.out.println("Is book 1 equal to book 1?" + book1.equals(copyOfBook1));
        System.out.println("Book1 hashcode: " + book1.hashCode());
        System.out.println("Second book1 hashcode: " + copyOfBook1.hashCode());
        System.out.println();

        library.returnItem(book1, user1);
        System.out.println();
    }
}