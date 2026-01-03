public abstract class LibraryItem {
    private int id;
    private String title;
    private boolean taken;

    public LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
        this.taken = false;
    }

    public int getId(){return id;}
    public void setId(int id){this.id = id;}

    public String getTitle(){return title;}
    public void setTitle(String title){this.title = title;}

    public boolean isTaken(){return taken;}
    public void setTaken(boolean taken){this.taken = taken;}
    public boolean isAvailable(){return !taken;}

    @Override
    public String toString(){return "Item{id= " + id + ", title= " + title + ", status= " + (taken ? "Taken" : "Available") + "}";}

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if (o == null) return false;

        if(this.getClass() != o.getClass()) return false;

        LibraryItem other = (LibraryItem) o;
        return this.id == other.id;
    }
    @Override
    public int hashCode() {return Integer.hashCode(id);}
}