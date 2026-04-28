package services;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import DAO.AttendenceDao;
import DAO.StudentDao;
import model.Attendence;
import model.Message;
import model.StudentAttendence;
import model.StudentModel;

public class AttendenceServices {
    public  Message getStList(String batch){
        List <StudentModel> students;
        Message <List> m;
        students=StudentDao.getStList(batch);
        if (students.size()<1){
             m=new Message(true, "Something is wrong in Exam Data ", students);
             return m;
        }
        
 m=new Message(true, "List Fetched ", students);

return m;
    }
    public Message validateAttendence(JTable table,String branch,String batch,String sem,String exName, String subName) {
        
        Message m = null;
        List<Attendence> attendences = new ArrayList<>();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        ;
        for (int i = 0; i < model.getRowCount(); i++) {
            int roll = (int) model.getValueAt(i, 0);
            String regdNo = (String) model.getValueAt(i, 1);
            boolean present = (boolean) model.getValueAt(i, 3);
            attendences.add(new Attendence( roll, regdNo, subName, present));
        }
        AttendenceDao ex = new AttendenceDao();
        if (ex.storeAttendence(attendences,branch,batch,sem,exName,subName)) {
            m = new Message(true, "Attendence Saved", null);

        } else {
            m = new Message(false, "Failled to store Attendence", null);
        }

        return m;
    }
    public Message getAttendence(String branch,String batch,String sem,String exName,String subName){
        System.out.println("getting......");
     List<StudentAttendence> studentAttendences=  AttendenceDao.getAttendence(branch, batch, sem, exName, subName);
     Message m;
     if(studentAttendences.size()==0){
        return m=new Message<>(false, "Failled To Get List", null);
     }
     for (StudentAttendence studentAttendence : studentAttendences) {
        System.out.println("Present ?:"+studentAttendence.getPresent());
     }
     return m=new Message<List<StudentAttendence>>(true, "List Fetched wow!!", studentAttendences);  
    }
}
