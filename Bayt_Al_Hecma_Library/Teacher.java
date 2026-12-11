package Bayt_Al_Hecma_Library;

public class Teacher extends Member {
    private String department;

    public Teacher(String name, int membershipId,  String department) {
        super(name, membershipId, "Teacher", 5);
        if(department!=null&& !department.isBlank())
           this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
     public String getExtraDetail(){
        return " Department:  "+department;
    }
}
