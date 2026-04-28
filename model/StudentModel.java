package model;

public class StudentModel {
   private String stName;
   private String batch;
   private String branch;
   private int rollno;
   private String regdNo;
   
   public StudentModel(String stName,String batch,String branch,String regdNo,int rollno){
    this.batch=batch;
    this.branch=branch;
    this.stName=stName;
    this.regdNo=regdNo;
    this.rollno=rollno;
   }
   public String getName(){
        return stName;
    }
       public String getBatch(){
        return batch;
    }

       public String getBranch(){
        return branch;
    }

       public String getRegd(){
        return regdNo;
    }
    public int getRoll(){
        return rollno;
    }

}
