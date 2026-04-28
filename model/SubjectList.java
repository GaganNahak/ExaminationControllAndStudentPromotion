package model;

public class SubjectList {
   private String subName;
   private int subId;
   private int examId;
    public SubjectList(String subName,int subId,int examId){
        this.examId=examId;
        this.subName=subName;
        this.subId=subId;
    }

    public int getExamId(){
        return examId;
    }
    public int getSubId(){
        return subId;
    }
    public String getSubName(){
        return subName;
    }
}
