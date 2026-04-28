package model;

public class Attendence {
    // private int examId;
    private int rollNo;
    private String regdNo;
    private String subject;
    private boolean present;

    public Attendence(int rollNo,String regdNo,String subject,boolean present){
        // this.examId=examId;
        this.regdNo=regdNo;
        this.rollNo=rollNo;
        this.subject=subject;
        this.present=present;
    }

    // public int getExamId(){
    //     return examId;
    // }
     public int getRoll(){
        return rollNo;
    }
     public String getRegdNo(){
        return regdNo;
    }
     public String getSub(){
        return subject;
    }
    public boolean getPresent(){
        return present;
    }
}
