package Bayt_Al_Hecma_Library;

public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(int catalogueId, String title, int issueNumber) {
        super(catalogueId, title, "Magazine", 0.25);
        if(issueNumber>0)
            this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }
    @Override
    public String getExtraDetail(){
        return "Issue:"+issueNumber;
    }
}
