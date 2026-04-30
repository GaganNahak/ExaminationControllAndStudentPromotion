/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package UIComponents;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.time.*;
import javax.swing.*;

import model.User;

import java.time.*;


/**
 *
 * @author Gagan Nahak
 */
public class AdminDashboard extends javax.swing.JFrame {
    User user=null;
    boolean isAdmin=false;
      public AdminDashboard(User user){
        this.user=user;
        initComponents();
      }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        if(user.getPrio()==1){
            isAdmin=true;
        }
        header = new javax.swing.JPanel();
        closeBtn = new javax.swing.JButton();
        logoutBtn = new javax.swing.JButton();
        titleLabel = new javax.swing.JLabel();
        sidebar = new javax.swing.JPanel();
        sideBarLabel = new javax.swing.JLabel();
        dateLabel = new javax.swing.JLabel();
        timeLabel = new javax.swing.JLabel();
        dateCont = new javax.swing.JLabel();
        timeCont = new javax.swing.JLabel();
        createUserBtn = new javax.swing.JButton();
        publishBtn = new javax.swing.JButton();
        stPromote = new javax.swing.JButton();
        scheduleBtn = new javax.swing.JButton();
        atdBtn = new javax.swing.JButton();
        mrkUpBtn = new javax.swing.JButton();
        chBtn=new JButton("Change Password");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new java.awt.Color(255, 102, 255));
        setMinimumSize(new java.awt.Dimension(1000, 600));
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);
        setTitle("Admin Dashboard (ECSPS)");
        setResizable(false);
        setUndecorated(true);
        System.out.println("Admin Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        // setLocationRelativeTo(null);

        header.setBackground(new java.awt.Color(0, 51, 51));
        header.setForeground(new java.awt.Color(242, 242, 242));
        header.setToolTipText("Exam Control And Student Promotion System");
        header.setMinimumSize(new java.awt.Dimension(1200, 50));

        closeBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/close.png"))); // NOI18N
        closeBtn.setOpaque(true);
        closeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                
            }
        });

        logoutBtn.setBackground(new java.awt.Color(51, 51, 0));
        logoutBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/switch.png"))); // NOI18N
        logoutBtn.setBorder(null);
        logoutBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginBox();
                dispose();
            }
        });
        

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(242, 242, 242));
        titleLabel.setText("Examination Controll And Student Promotion");

        javax.swing.GroupLayout headerLayout = new javax.swing.GroupLayout(header);
        header.setLayout(headerLayout);
        headerLayout.setHorizontalGroup(
            headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, headerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 566, Short.MAX_VALUE)
                .addComponent(logoutBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(closeBtn)
                .addContainerGap())
        );
        headerLayout.setVerticalGroup(
            headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, headerLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(titleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(closeBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                    .addComponent(logoutBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        getContentPane().add(header);
        header.setBounds(0, 0, 1000, 55);

        sidebar.setBackground(new java.awt.Color(204, 0, 204));
        sidebar.setToolTipText("Wel Come");
        sidebar.setPreferredSize(new java.awt.Dimension(169, 268));
        sidebar.setLayout(null);

        sideBarLabel.setBackground(new java.awt.Color(204, 0, 204));
        sideBarLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        sideBarLabel.setForeground(new java.awt.Color(242, 242, 242));
        sideBarLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideBarLabel.setText("WelCome  "+user.getName());
        sideBarLabel.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        sidebar.add(sideBarLabel);
        sideBarLabel.setBounds(0, 110, 260, 120);

        dateLabel.setBackground(new java.awt.Color(255, 255, 255));
        dateLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        dateLabel.setForeground(new java.awt.Color(255, 255, 255));
        dateLabel.setText("Date:");
        sidebar.add(dateLabel);
        dateLabel.setBounds(10, 20, 40, 20);
        
        

        timeLabel.setBackground(new java.awt.Color(255, 255, 255));
        timeLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        timeLabel.setForeground(new java.awt.Color(255, 255, 255));
        timeLabel.setText("Time:");
        sidebar.add(timeLabel);
        timeLabel.setBounds(10, 50, 40, 20);

        dateCont.setBackground(new java.awt.Color(255, 255, 255));
        dateCont.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        dateCont.setForeground(new java.awt.Color(255, 255, 255));
        sidebar.add(dateCont);
        dateCont.setBounds(60, 20, 110, 20);
        LocalDate date=LocalDate.now();
        dateCont.setText(date.toString());

        timeCont.setBackground(new java.awt.Color(255, 255, 255));
        timeCont.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        timeCont.setForeground(new java.awt.Color(255, 255, 255));
        sidebar.add(timeCont);
        timeCont.setBounds(60, 45, 80, 30);
        Timer timer=new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LocalTime time =LocalTime.now();
                timeCont.setText(time.toString().substring(0,8));
            }
        });
        timer.start();

        chBtn.setBackground(Color.pink);
        chBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        chBtn.setForeground(new java.awt.Color(255, 255, 255));
        sidebar.add(chBtn);
        chBtn.setBounds(20,260,200,40);
        chBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println(user.getId());
                // ChangePassword ch=new ChangePassword(user);
                ChangePassword ch=new ChangePassword(user);
                ch.setVisible(true);
            }
        });


        getContentPane().add(sidebar);
        sidebar.setBounds(0, 47, 240, 540);

        createUserBtn.setBackground(isAdmin?new java.awt.Color(68, 200, 144): new java.awt.Color(0, 100, 0));
        createUserBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        createUserBtn.setForeground(new java.awt.Color(242, 242, 242));
        createUserBtn.setText("User Management");
        createUserBtn.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        createUserBtn.setEnabled(isAdmin);
        
        getContentPane().add(createUserBtn);
        createUserBtn.setBounds(250, 80, 736, 40);
        createUserBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                Usercreation u=new Usercreation(user);
                u.setVisible(true);
            }
        });

        publishBtn.setBackground(isAdmin?new java.awt.Color(255, 175, 118):new java.awt.Color(100, 0, 0));
        publishBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        publishBtn.setForeground(new java.awt.Color(242, 242, 242));
        publishBtn.setText("Publish Result");
        publishBtn.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        publishBtn.setEnabled(isAdmin);
      
        getContentPane().add(publishBtn);
        publishBtn.setBounds(250, 140, 240, 40);
        publishBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                PublishResult pr=new PublishResult(user);
                pr.setVisible(true);
            }
        });

        stPromote.setBackground(new java.awt.Color(80, 167, 255));
        stPromote.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        stPromote.setForeground(new java.awt.Color(242, 242, 242));
        stPromote.setText("Promote");
        stPromote.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
       
        getContentPane().add(stPromote);
        stPromote.setBounds(700, 140, 250, 40);

        stPromote.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Promotion pr=new Promotion();
                pr.setVisible(true);
            }
        });

        scheduleBtn.setBackground(new java.awt.Color(65, 234, 78));
        scheduleBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        scheduleBtn.setForeground(new java.awt.Color(255, 255, 255));
        scheduleBtn.setText("Exam Management");
        scheduleBtn.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(scheduleBtn);
        scheduleBtn.setBounds(250, 240, 240, 35);
        scheduleBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // dispose();
                ExamSchedule excs=new ExamSchedule(user);
                excs.setVisible(true);
                //  SubjectSchdeule sc=new SubjectSchdeule(12);
                // sc.setVisible(true);
                dispose();
            }
        });

        atdBtn.setBackground(new java.awt.Color(0, 204, 204));
        atdBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        atdBtn.setForeground(new java.awt.Color(242, 242, 242));
        atdBtn.setText("Attendence");
        atdBtn.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(atdBtn);
        atdBtn.setBounds(710, 230, 240, 38);
        atdBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                ExamAttendence ea=new ExamAttendence(user);
                ea.setVisible(true);
            }
        });

        mrkUpBtn.setBackground(new java.awt.Color(255, 51, 51));
        mrkUpBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        mrkUpBtn.setForeground(new java.awt.Color(242, 242, 242));
        mrkUpBtn.setText("Update Mark");
        mrkUpBtn.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(mrkUpBtn);
        mrkUpBtn.setBounds(250, 340, 736, 34);
        mrkUpBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                UpdateMark up=new UpdateMark(user);
                up.setVisible(true);
            }
        });
    }// </editor-fold>//GEN-END:initComponents

  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton atdBtn;
    private javax.swing.JButton closeBtn;
    private javax.swing.JButton createUserBtn;
    private javax.swing.JLabel dateCont;
    private javax.swing.JLabel dateLabel;
    private javax.swing.JPanel header;
    private javax.swing.JButton logoutBtn;
    private javax.swing.JButton mrkUpBtn;
    private javax.swing.JButton publishBtn;
    private javax.swing.JButton scheduleBtn;
    private javax.swing.JLabel sideBarLabel;
    private javax.swing.JPanel sidebar;
    private javax.swing.JButton stPromote;
    private javax.swing.JLabel timeCont;
    private javax.swing.JLabel timeLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JButton chBtn;
    // End of variables declaration//GEN-END:variables
}
