package model;

public class StudentAttendence {
     private int rollNo;
    private String regdNo;
    private String studentName;
    private boolean present;

    public StudentAttendence(int rollNo,String regdNo,String studentName,boolean present){
         this.regdNo=regdNo;
        this.rollNo=rollNo;
        this.studentName=studentName;
        this.present=present;
    }
     public int getRoll(){
        return rollNo;
    }
     public String getRegdNo(){
        return regdNo;
    }
     public String getStudent(){
        return studentName;
    }
    public boolean getPresent(){
        return present;
    }
}
