package services;

import java.util.ArrayList;
import java.util.List;

import DAO.PublishDao;
import model.MarksheetModel;
import model.Message;

public class PublishServices {
   public Message getResult(String branch,String batch,String sem,String exName){
    
    if(branch.isEmpty() || batch.isEmpty() || sem.isEmpty() || exName.isEmpty()){
        return new Message<>(false, "There Might Be Empty Field", null);
    }
    List<MarksheetModel> markSheets=new ArrayList<>();
    markSheets=PublishDao.getResult(branch, batch, sem, exName);
    if(markSheets.size()>0){
      return new Message<>(true, "Successful To Get Exam Data", markSheets);  
    }

    return new Message<>(false, "Failled To Get Exam Data", null);
   } 
}
