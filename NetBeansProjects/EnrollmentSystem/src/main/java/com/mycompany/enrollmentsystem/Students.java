/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.enrollmentsystem;

/**
 *
 * @author Jeltantay
 */
public class Students {
    public void newstudents(int studid, String studname, String studadd, String studcrs, String studgender, String yrlvl){
        EnrollmentSystem b = new EnrollmentSystem();
        b.DBConnect();
        
    String query = "insert into Students values("+ studid + ",'"+ studname +"'"+ studadd + ",'"+ studcrs + ",'"+ studgender + ",'"+ yrlvl + ",')";   
        try{
        b.st.executeUpdate(query);
        }catch(Exception ex){
            System.out.println("Failed to insert" + ex);
        }
    }
    
    public void delete_student(int studid){
        EnrollmentSystem b = new EnrollmentSystem();
        b.DBConnect();
        
    String query = "delete from students where studid="+studid;
        try{
        b.st.executeUpdate(query);
        }catch(Exception ex){
            System.out.println("Failed to delete" + ex);
    }
    }
    public void update_student(int studid, String studname, String studadd, String studcrs, String studgender, String yrlvl){
      EnrollmentSystem b = new EnrollmentSystem();
        b.DBConnect();
        
    String query = "update students set studname=''" +studname + "', studadd='mati'" +studadd + "',studcrs='bsit' where studid="+studid;
        try{
        b.st.executeUpdate(query);
        }catch(Exception ex){
            System.out.println("Failed to delete" + ex);
    }  
    }
}
