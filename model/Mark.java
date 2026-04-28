package model;

public class Mark {
    private int mark;
    private int roll;
    private String subject;
    private String regdNo;
    // private int examId;

    public Mark(int mark,int roll,String subject,String regdNo){
        this.mark=mark;
        this.roll=roll;
        this.regdNo=regdNo;
        this.subject=subject;
        // this.examId=examId;
    }

    public int getMark(){
        return mark;
    }
    public int getRoll(){
        return roll;
    }
    //  public int getExamId(){
    //     return examId;
    // }
    public String getRegd(){
        return regdNo;
    }
    public String getSub(){
        return subject;
    }
    
}
