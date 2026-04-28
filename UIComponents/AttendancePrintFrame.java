package UIComponents;

import model.MarksheetModel;
import model.StudentAttendence;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.util.ArrayList;
import java.util.List;

public class AttendancePrintFrame extends JFrame implements Printable{

    private List<StudentAttendence> attendences;
     private List<JPanel> pages = new ArrayList<>();

    private JScrollPane scrollPane;
    private JPanel pagesContainer;
    private JPanel TopHeader;
    private String branch;
    private String batch;
    private String sem;
    private String sub;
    private String exName;

    public AttendancePrintFrame( List<StudentAttendence> attendences,String batch,String branch,String sem,String sub,String exName) {
        this.sem=sem;
        this.batch=batch;
        this.branch=branch;
        this.attendences = attendences;
        this.sub=sub;
        this.exName=exName;

        initComponents();
        loadPages();
        

    }

     private void initComponents() {

        setTitle("Marksheet Print Preview");
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.BLACK);
        setUndecorated(true);

         TopHeader = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    TopHeader.setPreferredSize(new Dimension(100,40));
    TopHeader.setBackground(Color.BLACK);

    JButton printBtn = new JButton("Print");
    TopHeader.add(printBtn);
    JButton bkBtn = new JButton("Back");
    TopHeader.add(bkBtn);
    bkBtn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            dispose();
        }
    });
printBtn.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println(pagesContainer.getWidth());
        System.out.println(pagesContainer.getHeight());
        doPrint();
    }
});
    add(TopHeader, BorderLayout.NORTH);
        
        pagesContainer = new JPanel();
        pagesContainer.setBackground(Color.black);
        pagesContainer.setLayout(
                new BoxLayout(pagesContainer, BoxLayout.Y_AXIS));

        scrollPane = new JScrollPane(pagesContainer);
        add(scrollPane);
        scrollPane.setBorder(new EmptyBorder(40,20,20,20));
        scrollPane.setBackground(Color.BLACK);
        
    }

    private JPanel createA4Page() {

        Dimension A4 = new Dimension(794, 1123);

        JPanel page = new JPanel(new BorderLayout());
        page.setPreferredSize(A4);
        page.setMaximumSize(A4);
        page.setBackground(Color.WHITE);
        page.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        // -------- HEADER ----------
        JPanel header = new JPanel(new GridLayout(3, 1));
        header.setPreferredSize(new Dimension(794, 150));

        JLabel college = new JLabel("Academy Of Technocrats, Berhampur",
                JLabel.CENTER);
        college.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JLabel exam = new JLabel(exName+" Examination", JLabel.CENTER);

        JLabel info = new JLabel(
                "Branch:"+ branch+"   Semester:" +sem +"   Batch:"+batch+"   sub:"+sub,
                JLabel.CENTER);

        header.add(college);
        header.add(exam);
        header.add(info);

        page.add(header, BorderLayout.NORTH);

        // -------- STUDENT AREA ----------
        JPanel studentArea = new JPanel();
        studentArea.setLayout(
                new BoxLayout(studentArea, BoxLayout.Y_AXIS));

        page.putClientProperty("studentArea", studentArea);

        page.add(studentArea, BorderLayout.CENTER);

        return page;
    }


    // LOAD DATA INTO PAGES
  
    private void loadPages() {

        int count = 0;
        JPanel studentArea = null;
        // JPanel stTitle=new JPanel();
        

        for (StudentAttendence att : attendences) {

            // New page after 50 students
            if (count % 50 == 0 || count==0) {
                JPanel titleRow = new JPanel(new GridLayout(1, 4));
                JPanel page = createA4Page();
                titleRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
                titleRow.add(new JLabel("Roll No"));
                titleRow.add(new JLabel("Regd No"));
                titleRow.add(new JLabel("Student Name"));
                titleRow.add(new JLabel("Present Status"));
                studentArea = (JPanel) page.getClientProperty("studentArea");
                studentArea.add(titleRow);
                page.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createEmptyBorder(10,10,10,10),
        BorderFactory.createLineBorder(Color.GRAY)
));
                pagesContainer.add(page);
                 pages.add(page);
                pagesContainer.add(Box.createVerticalStrut(20));
            }

            JPanel row = new JPanel(new GridLayout(1, 3));
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));

            row.add(new JLabel(String.valueOf(att.getRoll())));
            row.add(new JLabel(att.getRegdNo()));
            row.add(new JLabel(att.getStudent()));
           if (att.getPresent()) {
            row.add(new JLabel("Present"));
           } else {
            row.add(new JLabel("Absent"));
           }

            studentArea.add(row);

            count++;
        }

        pagesContainer.revalidate();
        pagesContainer.repaint();
    }
   
    private void doPrint(){
         PrinterJob job= PrinterJob.getPrinterJob();
         job.setPrintable(this);
         if(job.printDialog()){
            try {
                job.print();
            } catch (Exception e) {
                // TODO: handle exception
                e.printStackTrace();
            }
         }
    }

    @Override
    public int print(Graphics graphics, PageFormat pageFormat,int pageIndex) throws PrinterException {

        if (pageIndex >= pages.size()) {
            return NO_SUCH_PAGE;
        }

        JPanel page = pages.get(pageIndex);
        Graphics2D g2d = (Graphics2D) graphics;
        g2d.translate(pageFormat.getImageableX(),pageFormat.getImageableY());
        double scaleX = pageFormat.getImageableWidth() / page.getWidth();
        double scaleY = pageFormat.getImageableHeight() / page.getHeight();
        double scale = Math.min(scaleX, scaleY);
        g2d.scale(scale, scale);
        page.printAll(g2d);
        return PAGE_EXISTS;
    }
    

}