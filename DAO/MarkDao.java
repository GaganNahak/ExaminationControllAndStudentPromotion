package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import DB.DatabaseConn;
import model.Mark;
import model.MarksheetModel;

public class MarkDao {
    public boolean storeMark(List<Mark> marks,String batch,String branch,String sem,String exName){
        Connection dbc=DatabaseConn.getConnection();
          PreparedStatement ps;
        try {
            
            String qry="select examid from exam where batch=? and examName=?  and branch=? and Semester=?;";
            String query="INSERT INTO stMark (mark,rollNo,regdNo,subject,examId) VALUES(?,?,?,?,?)";
            ps=dbc.prepareStatement(qry);
            ps.setString(1, batch);
            ps.setString(2, exName);
            ps.setString(3, branch);
            ps.setString(4, sem);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                int examId=rs.getInt("examID");
                ps=dbc.prepareStatement(query);
            for (Mark mark : marks) {
               ps.setInt(1, mark.getMark()); 
               ps.setInt(2,mark.getRoll());
               ps.setString(3,mark.getRegd());
               ps.setString(4,mark.getSub());
               ps.setInt(5,examId);

               ps.addBatch();
            }
            if(ps.executeBatch().length>0){
                return true;
            }
            }
             
        } catch (Exception e) {
            e.printStackTrace();
        }
    
return false;
    }


    public static boolean updateMark(List<Mark> marks,String batch,String branch,String sem,String exName){
        Connection conn=DatabaseConn.getConnection();
        PreparedStatement ps;
        String qry="select examid from exam where batch=? and examName=?  and branch=? and Semester=?;";
        String qry1="UPDATE stmark set mark=? where examid=? and subject=? and rollNo=?";
        try {
            ps=conn.prepareStatement(qry);
             ps.setString(1, batch);
            ps.setString(2, exName);
            ps.setString(3, branch);
            ps.setString(4, sem);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                int examId=rs.getInt("examID");
                ps=conn.prepareStatement(qry1);
                for (Mark mark : marks) {
                    System.out.println(mark.getMark());
                   ps.setInt(1, mark.getMark());
                   ps.setInt(2, examId); 
                   ps.setString(3, mark.getSub());
                    ps.setInt(4, mark.getRoll()); 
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

    public static List<MarksheetModel> getMarkSheet(String subject,String batch,String branch,String sem,String exName){
        List<MarksheetModel> marks=new ArrayList<>();
        String qry="select s.stName,s.rollNo,s.regdNo,m.mark from std s inner join stMark m on s.rollNo=m.rollNo inner join exam e on m.examid=e.examId where m.subject=? and s.batch=? and e.branch=? and e.examName=?;";
        Connection conn=DatabaseConn.getConnection();
        PreparedStatement ps;
        try {
            ps=conn.prepareStatement(qry);
            ps.setString(1, subject);
            ps.setString(2, batch);
            ps.setString(3, branch);
            ps.setString(4, exName);
            ResultSet rs=ps.executeQuery();
            while (rs.next()) {
                MarksheetModel markModel=new MarksheetModel(rs.getString("stname"),rs.getInt("mark"),rs.getInt("rollNo"),rs.getString("regdNo"));
                marks.add(markModel);
            }
            
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }

        return marks;
    }
}
