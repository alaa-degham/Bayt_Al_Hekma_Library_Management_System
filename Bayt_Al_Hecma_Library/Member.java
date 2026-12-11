package Bayt_Al_Hecma_Library;

public class Member {
    private String name;
    private int membershipId;
    private String typeName;
    private int borrowingLimit;
    private int heldCount=0;
    public Member(String name, int membershipId, String typeName, int borrowingLimit) {
        if(name!=null&&!name.isBlank())
            this.name = name;
        if(  membershipId>0)
            this.membershipId = membershipId;
        this.typeName = typeName;
        this.borrowingLimit = borrowingLimit;
    }

    public String getName() {
        return name;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public String getTypeName() {
        return typeName;
    }

    public int getBorrowingLimit() {
        return borrowingLimit;
    }

    public int getHeldCount() {
        return heldCount;
    }

    public  boolean canBorrow(){
        if(heldCount<borrowingLimit)
            return true;
        return false;
    }
    public void addBorrowed(){
        if(canBorrow())
            heldCount++;
    }
    public void removeBorrowed(){
        if(heldCount>0)
            heldCount--;
    }
    public String getSummary(){


        return  typeName+ " ID: " + membershipId +"  |  " +"name is  "+name  +"  |  " + getExtraDetail()+" held  " +heldCount  +"/"+ borrowingLimit;
    }
    public String getExtraDetail(){
        return "";
    }




}
