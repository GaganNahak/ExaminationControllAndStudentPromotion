package services;

import java.util.List;

import javax.swing.JOptionPane;

import DAO.UserDao;
import model.Message;
import model.User;

public class UserService {
    public static boolean useraddValidator(String fullName,String password,String role,int priority){
        if(fullName.isEmpty() || password.isEmpty() || role.isEmpty() ){
            // JOptionPane.showMessageDialog(null,"Blank field submiton");
            System.out.println("There might be blank field");
            return false;
        }
        User user=new User(fullName, password, role, priority);
        return UserDao.addUser(user);
        
    }
    public static User userLoginValidator(String id,String pwd){

        User u=null;
        if(id.isEmpty() || pwd.isEmpty()){
            return u;
        }
        u=UserDao.getUser(id);
        if(pwd.equals(u.getPassword())){
           return u; 
        }
        else{
            u=null;
        }
        return u;
        
        
    }
    public Message changePassword(int id,String dbPass,String curpassword,String newPass,String confPass){
        if(curpassword.isEmpty() || newPass.isBlank() || confPass.isEmpty()){
            return new Message<>(false, "There Might Be Empty Field", null);
        }else if(!(dbPass.equals(curpassword))){
           return new Message<>(false, "Invalid Current Password", null); 
        }else if(newPass.equals(curpassword)){
           return new Message<>(false, "Current Password And New Must Be Different", null); 
        }
        else if(!(newPass.equals(confPass))){
            return new Message<>(false, "New Password Must Equal To Current Password", null);
        }

       boolean isUpdated= UserDao.changePassword(id, newPass);
        // return new Message<>(tr, "There Might Be Empty Field", null);
        if (isUpdated) {
           return new Message<>(true, "Password Changed !!", null);  
        }
            return new Message<>(false, "Internal Error !!", null);
       
    }
    public Message updateUser(String fName,String role,int oldPrio,int id,int prio){
        if(oldPrio==1){
            System.out.println(prio);
            return new Message<>(false, "Cannot Update User With Priority 1", null);
        }
        else if (!(fName.isEmpty() || role.isEmpty()) ) {
          boolean isUserUpdated=  UserDao.updateUser(fName, role, prio, id);
          if(isUserUpdated){
            return new Message<>(isUserUpdated, "User Updated", null);
          }
        }
        return new Message<>(false, "Failled To Update User", null);
    }

    public Message deleteUser(int id,int prio){
        if (prio==1) {
          return new Message<>(false, "Cannot Delete User With Priority 1", null);  
        }
        else{
           boolean isUserDeleted= UserDao.deleteUser(id);
           if (isUserDeleted) {
            return new Message<>(isUserDeleted, "User Deleted", null);
           }
        }
        return new Message<>(false, "Failled To Delete", null);
    }

    public Message getAllUsers(){

        List<User> user=UserDao.fetchUser();
        if (user.size()>0) {
            return new Message<>(true, "Users Fetched", user);
        }
        return new Message<>(false, "Failed To Get Users", null);
    }
}
