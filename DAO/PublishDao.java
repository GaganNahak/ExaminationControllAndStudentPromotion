package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import DB.DatabaseConn;
import model.MarksheetModel;

public class PublishDao {
    
    public static List<MarksheetModel> getResult(String branch,String batch,String sem,String exName){
        List<MarksheetModel> markSheets=new ArrayList<>();
        Connection conn=DatabaseConn.getConnection();
        PreparedStatement ps;
        String qry="select examid from exam where batch=? and examName=?  and branch=? and Semester=?;";
        String qry2="select s.rollNo,s.regdNo,s.stName,sum(mark) as totalMark from stMark inner join std s on s.rollNo=stmark.rollNo where examId=? group by s.rollNo;";
        try {
            ps=conn.prepareStatement(qry);
            ps.setString(1,batch);
             ps.setString(2,exName);
              ps.setString(3,branch);
               ps.setString(4,sem);
               ResultSet rs=ps.executeQuery();
               if(rs.next()){
                ps=conn.prepareStatement(qry2);
                int examid=rs.getInt("examId");
                 ps.setInt(1, examid);
                 rs=ps.executeQuery();
                 while (rs.next()) {
                    MarksheetModel marksheetModel=new MarksheetModel(rs.getString("stName"),rs.getInt("totalMark"),rs.getInt("rollNo"),rs.getString("regdNo"));
                    markSheets.add(marksheetModel);
                 }
               }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return markSheets;
    }
}
