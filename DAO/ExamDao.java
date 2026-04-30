package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import DB.DatabaseConn;
import model.Attendence;
import model.Exam;
import model.ExamSubject;
import model.SubjectList;

public class ExamDao {

  public static Exam storeExam(Exam exam) {
    StringBuilder query;
     PreparedStatement ps ;
     ResultSet resultSet;
     Connection dbc = DatabaseConn.getConnection();
       try {
    query=new StringBuilder("SELECT examID from exam where examName=? and batch=? and branch=? and Semester=?");
    ps = dbc.prepareStatement("SELECT examID from exam where examName=? and batch=? and branch=? and Semester=?");
    ps.setString(1, exam.getExName());
      ps.setString(2, exam.getBatch());
      ps.setString(3, exam.getBranch());
      ps.setString(4, exam.getSem());
      resultSet=ps.executeQuery();
      if(resultSet.next()){
          exam.setId(resultSet.getInt("examID"));
          exam.setIsExist(true);
          
          return exam;
      }

    ps=null;
     query =new StringBuilder("INSERT INTO exam (examName,batch,branch,Semester) VALUES(?,?,?,?)") ;
  
       ps = dbc.prepareStatement("INSERT INTO exam (examName,batch,branch,Semester) VALUES(?,?,?,?)");
      ps.setString(1, exam.getExName());
      ps.setString(2, exam.getBatch());
      ps.setString(3, exam.getBranch());
      ps.setString(4, exam.getSem());
      int isStored = ps.executeUpdate();
      if (isStored > 0) {
        String query2 = "SELECT examID from exam where examName=? and batch=? and branch=? and Semester=?";
        PreparedStatement ps2 = dbc.prepareStatement(query2);
        ps2.setString(1, exam.getExName());
        ps2.setString(2, exam.getBatch());
        ps2.setString(3, exam.getBranch());
        ps2.setString(4, exam.getSem());
        ResultSet rs = ps2.executeQuery();
        if (rs.next()) {
          exam.setId(rs.getInt("examID"));
          exam.setIsExist(false);
        }
        return exam;
      }
    } catch (Exception e) {
      return null;
    }
    return null;
  }
public static int getSems(String branch){
  Connection conn=DatabaseConn.getConnection();
  String query="SELECT totalSem from course where courseName=?";

  try {
    PreparedStatement ps=conn.prepareStatement(query);
    ps.setString(1,branch);
    ResultSet rs=ps.executeQuery();
    if(rs.next()){
      return rs.getInt("totalSem");
    }
    
  } catch (Exception e) {
    // TODO: handle exception
  }
return 0;
}
  public static ExamSubject storSubject(ExamSubject es) {
    Connection dbc = DatabaseConn.getConnection();
    String query = "INSERT INTO scheduledsubject(subid,date,stTime,enTime,examId) VALUES(?,?,?,?,?)";
    try {
      PreparedStatement ps = dbc.prepareStatement(query);
      ps.setInt(1, es.getSubId());
      ps.setDate(2, java.sql.Date.valueOf(es.getDate()));
      ps.setTime(3, java.sql.Time.valueOf(es.getStTime()));
      ps.setTime(4, java.sql.Time.valueOf(es.getEnTime()));
      ps.setInt(5, es.getExId());
      int isStored = ps.executeUpdate();
      if (isStored > 0) {
        return es;
      }
      return null;

    } catch (Exception e) {
      return null;
    }

  }

  public List<SubjectList> getSubjectName(String sem, String branch, String batch) {
    List<SubjectList> subLits = new ArrayList<>();
    Connection dbc=null;
    PreparedStatement ps=null;
    try {
      String query = "select s.subid, s.subname,cs.semester,c.coursename,cs.batch from coursesubject cs left  join course c on c.cid=cs.cid   join subjects s on s.subid=cs.subid where cs.batch=? and cs.semester=? and c.courseName=?;";
       dbc = DatabaseConn.getConnection();
       ps = dbc.prepareStatement(query);
      ps.setString(1, batch);
      ps.setString(2, sem);
      ps.setString(3, branch);
      System.out.println("Sem: "+sem+" batch: "+batch+" branch: "+branch);
      ResultSet rs = ps.executeQuery();
      while (rs.next()) {
        // System.out.println(rs.getString("subjectName"));
        subLits.add(new SubjectList(rs.getString("subname"),rs.getInt("subid"),0));
      }
      dbc.close();
      ps.close();
    } catch (Exception e) {
      e.printStackTrace();
      return subLits;
    }finally{
      
    }

    return subLits; 

  }

 
  public static List<ExamSubject> getExamData(String branch,String batch,String sem,String exName){
    List<ExamSubject> examDatas=new ArrayList<>();
    Connection conn=DatabaseConn.getConnection();
    String query="select e.examid,s.subName,s.subid,ss.date,ss.stTime,ss.enTime from scheduledSubject ss inner join subjects s on s.subid=ss.subid inner join exam e on e.examid=ss.examId where e.branch=? and e.Semester=? and e.batch=? and e.examname=?;";
    try {
      PreparedStatement ps=conn.prepareStatement(query);
      ps.setString(1, branch);
      ps.setString(2, sem);
      ps.setString(3, batch);
      ps.setString(4, exName);

      ResultSet rs=ps.executeQuery();
      while (rs.next()) {
        ExamSubject examSubject=new ExamSubject(rs.getString("subName"), rs.getInt("subid"),rs.getDate("date").toLocalDate(),rs.getTime("stTime").toLocalTime(),rs.getTime("entime").toLocalTime(), rs.getInt("examid"));
        examDatas.add(examSubject);
      }
    } catch (Exception e) {
      // TODO: handle exception
      e.printStackTrace();
    }finally{
      try {
        conn.close();
      } catch (Exception e) {
        // TODO: handle exception
      }
    }
    return examDatas;
  }
  public  static boolean updateExam(int subId,int examId,LocalDate updatedDate,LocalTime updatedStTime,LocalTime updatedEnTime,boolean forDelete){
    String query1="select scid from scheduledsubject where examid=? and subid=?";
    Connection conn=DatabaseConn.getConnection();
    PreparedStatement ps=null;
    try {
      ps=conn.prepareStatement(query1);
      ps.setInt(1, examId);
      ps.setInt(2,subId);
      ResultSet rs=ps.executeQuery();
      if(rs.next()){
        int scid=rs.getInt("scid");
        // String qry="update  scheduledSubject set stTime=?, entime=?,date=? where scid=?;";
        String qry;
        if(!forDelete){
          System.out.println("Scheduled Id: "+scid);
          qry="update  scheduledSubject set stTime=?, entime=?,date=? where scid=?";
          ps=conn.prepareStatement(qry);
        ps.setTime(1,java.sql.Time.valueOf(updatedStTime) );
        ps.setTime(2,java.sql.Time.valueOf(updatedEnTime) );
        ps.setDate(3,java.sql.Date.valueOf(updatedDate) );
        ps.setInt(4, scid);
        }else{
          System.out.println(scid);
          qry="DELETE FROM scheduledSubject where scid=?";
          ps=conn.prepareStatement(qry);
          ps.setInt(1, scid);
        }
        
        int row=ps.executeUpdate();
        if(row<1){
          System.out.println("Something went wrong");
          return false;
        }
        
      }
    } catch (Exception e) {
      // TODO: handle exception
      e.printStackTrace();
      return false;
    }
  return true;
  }
}
