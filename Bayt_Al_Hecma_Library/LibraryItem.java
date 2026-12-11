package Bayt_Al_Hecma_Library;


import java.util.Scanner;

public abstract class LibraryItem {
    private int catalogueId;
    private String title;
    private  String typeName;
    private double dailyLateFee;
    private int borrowerMemberId;

    public LibraryItem(int catalogueId, String title, String typeName, double dailyLateFee) {
        if(catalogueId>0)
            this.catalogueId = catalogueId;
        if(title != null && !title.isBlank())
            this.title = title;
        if(typeName!=null &&!typeName.isBlank())
             this.typeName = typeName;
        if(dailyLateFee>=0)
             this.dailyLateFee = dailyLateFee;
        this.borrowerMemberId = 0;
    }

    public int getCatalogueId() {
        return catalogueId;
    }

    public String getTitle() {
        return title;
    }

    public String getTypeName() {
        return typeName;
    }

    public double getDailyLateFee() {
        return dailyLateFee;
    }

    public int getBorrowerId() {
        return borrowerMemberId;
    }
    public boolean isAvailable(){
     return borrowerMemberId==0;
    }
    public boolean borrowBy( int memberId){
         if(memberId>0 && isAvailable()) {
             borrowerMemberId = memberId;
             return true;
         }
         return false;
    }
    public boolean returnBy( int memberId){
        if ( memberId >0 && memberId==borrowerMemberId)
        {
            borrowerMemberId=0;
            return true;
        }
    return false;
    }
    public double calculateLateFee( int daysLate){
        if (daysLate <= 0) {
            return 0.0;
        }
        return  dailyLateFee*daysLate ;
    }
    public String getSummary(){
        String states=isAvailable()?"Available":"Borrowed by member id:  "+borrowerMemberId;

       return typeName +"| ID :  "+ catalogueId+" | " +"title :   "+title+" | "+ getExtraDetail()+" | "+ states;
    }
    public abstract String getExtraDetail();
}
