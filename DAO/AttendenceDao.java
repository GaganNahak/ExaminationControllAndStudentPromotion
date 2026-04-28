package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import DB.DatabaseConn;
import model.Attendence;
import model.StudentAttendence;

public class AttendenceDao {
     public boolean storeAttendence(List<Attendence> attendences,String branch,String batch,String sem,String exName, String subName) {
    Connection dbc=DatabaseConn.getConnection();
    String qry1="select examid from exam where batch=? and examName=?  and branch=? and Semester=?;";
    String query="INSERT INTO examAttendence (rollno,present,examId,sub,regdno) VALUES(?,?,?,?,?)";
    try {
        PreparedStatement ps=dbc.prepareStatement(qry1);
        ps.setString(1, batch);
          ps.setString(2, exName);
            ps.setString(3, branch);
              ps.setString(4, sem);
        ResultSet rs=ps.executeQuery();
        if(rs.next()){
            int examId=rs.getInt("examid");
 ps=dbc.prepareStatement(query);
   for (Attendence attendence : attendences) {
    // System.out.println("DAO ExamID : "+attendence.getExamId());
    ps.setInt(1, attendence.getRoll());
    ps.setBoolean(2, attendence.getPresent());
    ps.setInt(3, examId);
    ps.setString(4,attendence.getSub());
    ps.setString(5,attendence.getRegdNo());

    ps.addBatch();
   }
if(ps.executeBatch().length>0){
  return true;
}
        }
      
    } catch (Exception e) {
      // TODO: handle exception
    e.printStackTrace();
    }
    return false;
  }
    public static List<StudentAttendence> getAttendence(String branch,String batch,String sem,String exName,String subName){
        List <StudentAttendence> attendences=new ArrayList<>();
        Connection conn=DatabaseConn.getConnection();
        PreparedStatement ps;
        System.out.println("Attendence Dao");
        String qry1="select examid from exam where batch=? and examName=?  and branch=? and Semester=?;";
        try {
            ps=conn.prepareStatement(qry1);
            ps.setString(1, batch);
            ps.setString(2, exName);
            ps.setString(3, branch);
            ps.setString(4, sem);
            ResultSet rs=ps.executeQuery();
            
            if(rs.next()){
                int examId=rs.getInt("examId");
                // System.out.println(rs.getInt("examid"));
                ps=null;
                String qry2="select ea.rollNo,ea.regdno,s.stName,ea.present  from examAttendence ea inner join std s on ea.rollno=s.rollno where examID=? and sub=?;";
                ps=conn.prepareStatement(qry2);
                ps.setInt(1,examId);
                ps.setString(2, subName);
                ResultSet result= ps.executeQuery();
                while (result.next()) {
                    System.out.println(result.getBoolean("present"));
                 StudentAttendence stAtt=new StudentAttendence(result.getInt("rollNo"),result.getString("regdno"),result.getString("stname"),result.getBoolean("present"));
                 attendences.add(stAtt);
                 System.out.println(stAtt.getPresent());
                }
            }
            
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
            return null;
        }

        return attendences;
    }
}
