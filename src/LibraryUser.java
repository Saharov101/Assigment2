public class LibraryUser {
    private String name;
    private int id;

    public LibraryUser(String name, int id){
        this.name = name;
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public void printInfo() {
        System.out.println("User name: " + name);
        System.out.println("Used ID: " + id);
    }
}