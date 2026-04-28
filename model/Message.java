package model;

public class Message <Type> {
   public boolean isValid;
  public  String message;
   public Type data;
    public Message(boolean isValid,String message,Type data){
        this.isValid=isValid;
        this.message=message;
        this.data=data;
    }
}
