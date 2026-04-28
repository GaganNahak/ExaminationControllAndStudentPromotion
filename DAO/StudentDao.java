package DAO;

import java.util.List;

import DB.DatabaseConn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.StudentModel;
public class StudentDao {
    public static List<StudentModel> getStList(String batch){
        System.out.println(batch);
        List<StudentModel> students=new ArrayList<>();

        try {
            Connection dbc=DatabaseConn.getConnection();
            String query="SELECT *from std where batch=?";
            PreparedStatement ps= dbc.prepareStatement(query);
            ps.setString(1,batch);
          ResultSet rs= ps.executeQuery();
          while (rs.next()) {
           StudentModel s=new StudentModel(rs.getString("stName"),
           rs.getString("batch"),rs.getString("branch"),rs.getString("regdNo"),rs.getInt("rollNo")) ;
           students.add(s);
           
        }

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e);
        }

        return students;
    }
}
