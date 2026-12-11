package Bayt_Al_Hecma_Library;

public class DVD extends LibraryItem {
    private int durationMinutes;

    public DVD(int catalogueId, String title, int durationMinutes) {
        super(catalogueId, title, "DVD", 1.00);
        if(durationMinutes>0)
             this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public String getExtraDetail(){
        return "Duration:"+getTitle()+"minutes";
    }
}
