package model;

public class User {
    private String fullName;
    private String password;
    private String role;
    private int priority;
    int id;
    public User(String fullName,String password,String role,int priority){
        this.fullName=fullName;
        this.password=password;
        this.role=role;
        this.priority=priority;
        
    }  
    public User(String fullName,String password,String role,int priority,int id){
        this.fullName=fullName;
        this.password=password;
        this.role=role;
        this.priority=priority;
        this.id=id;
        
    }  
    public User(){} 
    public String getName(){
        return fullName;
    }
    public String getPassword(){
        return password;
    }
    public String getRole(){
        return role;
    }
    public int getPrio(){
        return priority;
    }
public int getId(){
        return id;
    }
    public void setName(String fullName){
        this.fullName=fullName;
    }
    public void setRole(String role){
        this.role=role;
    }
    public void setPrio(int priority){
        this.priority=priority;
    }
    public void setPassword(String password){
        this.password=password;
    }
    public void setid(int id){
        this.id=id;
    }


}
