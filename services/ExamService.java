package services;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import DAO.AttendenceDao;
import DAO.ExamDao;
import model.Attendence;
import model.Exam;
import model.ExamSubject;
import model.Message;
import model.SubjectList;

public class ExamService {

    public int getSem(String branch) {

        return ExamDao.getSems(branch);
    }

    public Message valiDateExam(String examName, String batch, String branch, String semester) {
        Exam exData = null;
        if (examName.isEmpty() || semester.equals("Select Semester") || branch.equals("SELECT BRANCH")
                || batch.length() < 7) {
            Message<Exam> m = new Message(false, "There might be empty field or fasle data", exData);
            return m;
        }
        exData = new Exam(examName, batch, branch, semester);

        Exam exam = ExamDao.storeExam(exData);
        if (exam.isExist) {
            Message<Exam> m = new Message(false, "Exam Already Exist", exam);
            // System.out.println();
            return m;
        }
        Message<Exam> m = new Message(true, "Exam Created", exam);
        // System.out.println();
        return m;

    }

    public Message validateSub(String subName,int subid, String date, String stTime, String enTime, int examId) {
        ExamSubject es = null;
        if (subName.isEmpty() || date.isEmpty() || stTime.isEmpty() || enTime.isEmpty()) {
            Message<ExamSubject> m = new Message<ExamSubject>(false, "There might be empty field or fasle data", es);
            return m;
        }
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate dt;
        try {
            dt = LocalDate.parse(date, dtf);
        } catch (Exception e) {
            Message<ExamSubject> m = new Message(false, "Date must be in dd-mm-yyyy formate" + e, es);
            return m;
        }
        LocalTime stTm = LocalTime.parse(stTime);
        LocalTime enTm = LocalTime.parse(enTime);

        es = new ExamSubject(subName,subid, dt, stTm, enTm, examId);
        ExamDao.storSubject(es);
        Message<ExamSubject> m = new Message<ExamSubject>(true, "saved", es);
        return m;

    }

    public Message getSub(String branch, String sem, String batch) {
        List<SubjectList> subList = null;
        Message m = null;
        if (branch.isEmpty() || sem.isEmpty() || batch.isEmpty()) {
            return m = new Message<>(false, "Fill out above Fields", null);
        }

        ExamDao ed = new ExamDao();
        subList = ed.getSubjectName(sem,branch, batch);
        return m = new Message<List>(true, batch, subList);

    }

    
    public Message getExamData(String branch,String batch,String sem,String exName){
        if(batch.isEmpty() || branch.isEmpty() || sem.isEmpty() || exName.isEmpty()){
            return new Message(false, "Please Fill Out All Fields", null);
        }
        Message m=null;
    List<ExamSubject> examData= ExamDao.getExamData(branch, batch, sem, exName);
    if(examData.size()>0){
        m=new Message(true, "Data Fetched", examData);
    }else{
        m=new Message(false, "The Exam Might Not Exist please Add It", examData);
    }
    
        return m;
    }
    public Message updtadeExam(int subId,int examId,LocalDate updatedDate,LocalTime updatedStTime,LocalTime updatedEnTime,boolean forDelete){
        Message m=null;
     boolean isUpdated=   ExamDao.updateExam(subId, examId, updatedDate, updatedStTime, updatedEnTime, forDelete);
     if(isUpdated){
        return m=new Message<>(isUpdated, "Data Updated", null);
     }else{
        return m=new Message<>(isUpdated, "Something Went Wrong !!", null);
     }

    
    }
    
}
