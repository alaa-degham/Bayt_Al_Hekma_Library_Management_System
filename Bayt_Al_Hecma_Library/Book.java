package Bayt_Al_Hecma_Library;

public class Book extends LibraryItem {
    private String author;

    public Book(int catalogueId, String title, String author) {
        super(catalogueId, title, "BOOK",0.50 );
        if(author!=null&& !author.isBlank())
            this.author= author;
    }

    public String getAuthor() {
        return author;
    }
    @Override
     public String getExtraDetail(){
         return "Author: "+getAuthor();

    }
}
