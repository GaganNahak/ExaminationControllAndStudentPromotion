package model;

import java.sql.Date;
import java.sql.Time;

public class SchedulledSub {
    private String subName;
    private Date date;
    private Time time;
public SchedulledSub(String subName,Date date,Time time){
    this.subName=subName;
    this.time=time;
    this.date=date;
}
public String setSub(){
    return subName;
}
public Date setDate(){
    return date;
}
public Time setTime(){
    return time;
}
    
}
