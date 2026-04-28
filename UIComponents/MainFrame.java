/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package UIComponents;

import javax.swing.JDesktopPane;

/**
 *
 * @author Gagan Nahak
 */
public class MainFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainFrame.class.getName());

    /**
     * Creates new form MainFrame
     */
    public MainFrame() {
        initComponents();
      setLocationRelativeTo(null);
        setVisible(true);
    }

   private JDesktopPane _dp;
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {
        
        // AdminDashboard ad=new AdminDashboard();
        setResizable(false);
        setTitle("Exam Controll And Student Promotion System");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
       
        setSize(new java.awt.Dimension(1200, 700));
        _dp=new JDesktopPane();
        getContentPane().add(_dp);
//        AdminDashboard aD=new AdminDashboard(this);
//        _dp.add(aD);
//        aD.setVisible(true);
        
    }

    
   

  
}
