package model;

public class Exam {
    private int id;
    private String examName;
    private String batch;
    private String branch;
    private String semester;
    public boolean isExist;

    public Exam(){}
    
public Exam(String examName,String batch,String branch,String semester){
    this.examName=examName;
    this.batch=batch;
    this.branch=branch;
    this.semester=semester;
}
    public String getExName(){
        return examName;
    }
     public String getBatch(){
        return batch;
    }
     public String getBranch(){
        return branch;
    }
     public String getSem(){
        return semester;
    }
    public int getId(){
        return id;
    }
    public int setId(int id){
        this.id=id;
        return id;
    }
    public boolean setIsExist(boolean isExist){
        return this.isExist=isExist;
    }
}
