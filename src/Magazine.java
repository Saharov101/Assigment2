public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(int id,String title, int issuenumber){
        super(id, title);
        this.issueNumber = issuenumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    @Override
    public String toString(){
        return "Magazine{id =" + getId() + ", title='" + getTitle() + "', issueNumber=" + issueNumber + ", status=" + (isTaken() ? "Taken" : "Available") + "}";
    }
}