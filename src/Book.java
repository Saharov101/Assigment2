public class Book extends LibraryItem{
    private String author;

    public Book(int id, String title, String author){
        super(id, title);
        this.author = author;
    }

    public String getAuthor(){return author;}
    public void setAuthor(String author){this.author = author;}

    @Override
    public String toString(){
        return "Book{id=" + getId() + ", title='" + getTitle() + "'" + ", author= '" + author + "'" + ", status=" + (isTaken() ? "Taken" : "Available") + "}";
    }
}