/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package UIComponents;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Action;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import model.User;
import services.UserService;

/**
 *
 * @author Gagan Nahak
 */
public class LoginBox extends javax.swing.JFrame {

    /**
     * Creates new form LoginBox
     */
//    JFrame admin;
    public LoginBox() {
        // this.admin=admin;
        
        initComponents();
       
        
    }

    
    @SuppressWarnings("unchecked")
    
    private void initComponents() {

        pwdLabel = new javax.swing.JLabel();
        idLabel1 = new javax.swing.JLabel();
        idField1 = new javax.swing.JTextField();
        pwdField = new javax.swing.JPasswordField();
        lgnBtn = new javax.swing.JButton();
        header = new javax.swing.JLabel();

        getContentPane().setBackground(Color.decode("#355872"));
        setTitle("Login");
        getContentPane().setLayout(null);
        setSize(600,500);
        setVisible(true);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        pwdLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pwdLabel.setForeground(new java.awt.Color(242, 242, 242));
        pwdLabel.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        pwdLabel.setText("Password:");
        getContentPane().add(pwdLabel);
        pwdLabel.setBounds(140, 180, 70, 16);

        idLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        idLabel1.setForeground(new java.awt.Color(242, 242, 242));
        idLabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        idLabel1.setText("User ID:");
        getContentPane().add(idLabel1);
        idLabel1.setBounds(140, 130, 70, 16);

        idField1.setBackground(Color.decode("#F3F4F4"));
        idField1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(idField1);
        idField1.setBounds(260, 130, 180, 25);

        pwdField.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        pwdField.setBackground(Color.decode("#F3F4F4"));
        getContentPane().add(pwdField);
        pwdField.setBounds(260, 180, 180, 25);

        lgnBtn.setBackground(Color.decode("#4ED7F1"));
        lgnBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lgnBtn.setForeground(new java.awt.Color(102, 102, 102));
        lgnBtn.setText("Login");
        lgnBtn.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(lgnBtn);
        lgnBtn.setBounds(230, 250, 150, 26);

        header.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        header.setForeground(new java.awt.Color(242, 242, 242));
        header.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        header.setText("Exam Control And Student Promotion");
        getContentPane().add(header);
        header.setBounds(100, 25, 450, 50);
        lgnBtn.addActionListener(new ActionListener(){
          
           @Override
           public void actionPerformed(ActionEvent e) {
           
        User user=    UserService.userLoginValidator(idField1.getText(),pwdField.getText());
        if(user==null){
            JOptionPane.showMessageDialog(null, "User Not Found On These Credentials");
        }
        else{
             setVisible(false);
               dispose();
               AdminDashboard admin=new AdminDashboard(user);
               admin.setVisible(true);
               
        }
            
            
           }
        });
    }


   


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel header;
    private javax.swing.JTextField idField1;
    private javax.swing.JLabel idLabel1;
    private javax.swing.JButton lgnBtn;
    private javax.swing.JPasswordField pwdField;
    private javax.swing.JLabel pwdLabel;
    // End of variables declaration//GEN-END:variables
}
