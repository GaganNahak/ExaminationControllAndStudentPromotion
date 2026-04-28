package services;

import java.util.List;
import java.util.ArrayList;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import DAO.MarkDao;
import model.Message;
import model.Mark;
import model.MarksheetModel;

public class MarkUpdationService {
    public Message markUploader(JTable table, String subject,String batch,String branch,String sem,String exName) {
        Message m = null;
        List<Mark> marks = new ArrayList<>();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            
            try {
                int mark= Integer.parseInt(( model.getValueAt(i, 3).toString()));
            int roll=Integer.parseInt((model.getValueAt(i, 1)).toString());
            marks.add(new Mark(mark,
                    roll,
                    subject, 
                    (String) model.getValueAt(i, 2)));
            } catch (Exception e) {
                e.printStackTrace();
                return m=new Message(false, "Something Went Wrong In Mark Uploading ! ", null);
            }
        }
        MarkDao mud=new MarkDao();
        boolean isStored=mud.storeMark(marks,batch,branch,sem,exName);
        if(isStored){
            return m=new Message(isStored, "Marks Uploaded Successfully", null);
        }

        return m=new Message(isStored, "Something went wrong in storing marks", null);
    }
    public Message updateMark(JTable table, String subject,String batch,String branch,String sem,String exName){
        Message m=null;
        List<Mark> marks = new ArrayList<>();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            
            try {
                int mark= Integer.parseInt(( model.getValueAt(i, 3).toString()));
            int roll=Integer.parseInt((model.getValueAt(i, 1)).toString());
            marks.add(new Mark(mark,
                    roll,
                    subject, 
                    (String) model.getValueAt(i, 2)));
            } catch (Exception e) {
                e.printStackTrace();
                return m=new Message(false, "Something Went Wrong In Mark Uploading ! ", null);
            }
        }
       boolean isUpdated= MarkDao.updateMark(marks, batch, branch, sem, exName);
       if(isUpdated){
            return m=new Message(isUpdated, "Marks Updated Successfully", null);
        }

        return m=new Message(isUpdated, "Something Went Wrong In Updating Marks", null);

        
    }
    public Message getMark(String subject,String batch,String branch,String sem,String exName){
        Message m=null;
        List<MarksheetModel> marks=new ArrayList<>();
        marks=MarkDao.getMarkSheet(subject, batch, branch, sem, exName);
        if(marks.size()>0){
            return m=new Message<>(true, "Marks Fetched", marks);
        }
        else{
            return m=new Message<>(false, "Failed To Get Marks", null);
        }
        
    }
}
