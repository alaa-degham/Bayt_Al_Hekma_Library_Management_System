package Bayt_Al_Hecma_Library;

public class Student extends Member{
    private int grade;
    public Student(String name, int membershipId, int grade) {
        super(name, membershipId, "Student",3);
        if(grade>=1 && grade<=12)
             this.grade=grade;
    }
    public int getGrade() {
        return grade;
    }

    @Override
    public String getExtraDetail(){
        return "Grade: "+grade;
    }
}
