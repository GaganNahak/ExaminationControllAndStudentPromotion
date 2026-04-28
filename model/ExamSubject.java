package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class ExamSubject {
    private String subjectName;
    private int subId;
    private LocalDate date;
    private LocalTime stTime;
     private LocalTime enTime;
    private int examId;

    public ExamSubject(String subjectName,int subId,LocalDate date,LocalTime stTime,  LocalTime enTime,int examId){
        this.stTime=stTime;
        this.enTime=enTime;
        this.date=date;
        this.subjectName=subjectName;
        this.examId=examId;
        this.subId=subId;
    }

    public String getSubjectName(){
        return subjectName;
    }
    public LocalDate getDate(){
        return date;
    }
    public LocalTime getStTime(){
        return stTime;
    }
    public LocalTime getEnTime(){
        return enTime;
    }
    public int getExId(){
        return examId;
    }
     public int getSubId(){
        return subId;
    }
}
