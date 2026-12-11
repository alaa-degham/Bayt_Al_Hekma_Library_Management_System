package Bayt_Al_Hecma_Library;

public class Library {
    private LibraryItem[] items;
    private Member[] members;
    private int itemCount;
    private int memberCount;

    public Library() {
        this.items = new LibraryItem[10];
        this.members = new Member[10];
        this.itemCount = 0;
        this.memberCount = 0;
    }

    public LibraryItem findItem(int catalogueId) {

        for (int i = 0; i < items.length; i++) {
            if (items[i] != null && catalogueId == items[i].getCatalogueId()) {
                return items[i];
            }
        }
        return null;
    }

    public Member findMember(int memberShipId) {

        for (int i = 0; i < members.length; i++) {
            if (members[i] != null && members[i].getMembershipId() ==memberShipId) {
                return members[i];
            }
        }
        return null;
    }

    public boolean addItem(LibraryItem item) {
        if (item == null || item.getCatalogueId() <= 0 || item.getTitle() == null || item.getTitle().isBlank()) {
            System.out.println("invalid item details");
            return false;
        }
        if (itemCount >= items.length) {
            System.out.println("Item storage is full");
            return false;
        }
        if (findItem(item.getCatalogueId()) != null) {
            System.out.println("Duplicate catalogue ID.");
            return false;
        }
         items[itemCount++]=item;
        return true;

    }

    public boolean registerMember(Member member) {
        if (member == null || member.getMembershipId() <= 0 || member.getName() == null || member.getName().isBlank()) {
            System.out.println("invalid member details");
            return false;
        }
        if (memberCount >= members.length) {
            System.out.println("Member storage is full");
            return false;
        }
        if (findMember(member.getMembershipId())!= null) {
            System.out.println("Duplicate memberShip ID.");
            return false;
        }
        members[memberCount++]=member;
        return true;
    }

    public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);
        if (member == null || item == null) {
            System.out.println("Member or item not found.");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println(" item  is not Available");
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println("member is reached borrow limit");
            return false;
        }
        item.borrowBy(memberId);
        member.addBorrowed();
        return true;
    }

    public double returnItem(int memberId, int itemId, int daysLate) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);
        if (daysLate < 0 || member == null || item == null) {
            System.out.println(" Invalid return data or ID.");
            return -1;
        }
        if (item.getBorrowerId() != memberId){
            System.out.println("this member is not borrow this item");
            return -1;
        }
        double fee=item.calculateLateFee( daysLate);
        item.returnBy(memberId);
        member.removeBorrowed();
        return fee;
    }
    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items available.");
            return;
        }
        for (int i = 0; i < items.length; i++) {
            if (items[i] != null) {
                System.out.println(items[i].getSummary());
            }
        }
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members registered.");
            return;
        }
        for (int i = 0; i < members.length; i++) {
            if (members[i] != null) {
                System.out.println(members[i].getSummary());
            }
        }
    }
}


