package model;

public class MarksheetModel {
    private String stName;
    private int mark;
    private int rollNo;
    private String regdNo;

    public MarksheetModel(String stName,int mark,int rollNo,String regdNo){
        this.stName=stName;
        this.mark=mark;
        this.rollNo=rollNo;
        this.regdNo=regdNo;
    }

    public String getName(){
        return stName;
    }
    public String getRegd(){
        return regdNo;
    }
    public int getRoll(){
        return rollNo;
    }
    public int getMark(){
        return mark;
    }
}

