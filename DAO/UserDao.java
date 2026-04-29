package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.xml.crypto.Data;

import DB.DatabaseConn;
import model.User;

public class UserDao {
    public static boolean addUser(User user){
        Connection dbc= DatabaseConn.getConnection();
       
        String query="INSERT INTO user(fullname,password,role,priority)VALUES(?,?,?,?)";
        try  {
            PreparedStatement ps= dbc.prepareStatement(query);
            ps.setString(1, user.getName());
            ps.setString(2,user.getPassword());
            ps.setString(3,user.getRole());
            ps.setInt(4, user.getPrio());
            return ps.executeUpdate()>0;
        } catch (Exception e) {
             e.printStackTrace();
           return false;
          
        }
    }
    public static User getUser(String id){
        User u=null;
        int intId=Integer.parseInt(id);
        Connection dbc=DatabaseConn.getConnection();
        String query="SELECT * FROM user where id=?;";
        try {
            PreparedStatement ps= dbc.prepareStatement(query);
            ps.setInt(1,intId);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                u=new User();
                u.setName(rs.getString("fullname"));
                u.setPrio(rs.getInt("priority"));
                u.setRole(rs.getString("role"));
                u.setPassword(rs.getString("password"));
                u.setid(rs.getInt("id"));
                System.out.println(rs.getInt("id"));
                System.out.println(rs.getString("fullName"));
                return u;
            }
        } catch (Exception e) {
            e.printStackTrace();
           
        }
         return u;
    }

    public static boolean changePassword(int id,String pass){
        String qry="update user set password=? where id=?";
        Connection conn=DatabaseConn.getConnection();
        PreparedStatement ps;
        try {
            ps=conn.prepareStatement(qry);
            ps.setString(1, pass);
            ps.setInt(2, id);
            
           int row= ps.executeUpdate();
           System.out.println("Rows Affected"+row);
           if(row>0){
            return true;
           }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return false;
    }
    public static List<User> fetchUser(){
        List<User> users=new ArrayList<>();
        String qry="SELECT *FROM USER";
        
        Connection conn;
        try {
            conn=DatabaseConn.getConnection();
            Statement st=conn.createStatement();
            ResultSet rs=st.executeQuery(qry);
            while (rs.next()) {
                User user=new User(rs.getString("fullname"),rs.getString("password"),rs.getString("role"),rs.getInt("priority"),rs.getInt("id"));
                users.add(user);
            }
            

        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return users;
    }
    public static boolean updateUser(String fName,String role,int prio,int id){
        String qry="update user set fullName=?,role=?,priority=? where id=?";
        Connection conn;
        PreparedStatement ps;
        try {
            conn=DatabaseConn.getConnection();
            ps=conn.prepareStatement(qry);
            ps.setString(1, fName);
             ps.setString(2, role);
             ps.setInt(3, prio);
             ps.setInt(4, id);
           int row=  ps.executeUpdate();
           if(row>0){
            return true;
           }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public static boolean deleteUser(int id){
        String qry="delete from user where id=?";
        Connection conn;
        PreparedStatement ps;
        try {
            conn=DatabaseConn.getConnection();
            ps=conn.prepareStatement(qry);
            ps.setInt(1, id);
        int row=    ps.executeUpdate();
            if (row>0) {
               return true; 
            }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return false;
    }
}
