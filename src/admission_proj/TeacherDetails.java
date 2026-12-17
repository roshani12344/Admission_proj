/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admission_proj;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Scanner;
import java.sql.PreparedStatement;

/**
 *
 * @author PriyaShukla
 */
public class TeacherDetails {
 Connection con;
    Scanner s1;
    PreparedStatement st;
    ResultSet rs;
    int ch,id;
    TeacherDetails(Connection con, Scanner s1) {
    
        this.s1=s1;
         this.con=con;
         techer_record();
    }

    public void techer_record() {
        System.out.println("1...Attdeance record techer");
        System.out.println("2....view teacher record");
          System.out.println("3....add teacher record");
        System.out.println("4....update teacher record");
         System.out.println("5....delete teacher record");
         System.out.println("6....Teacher salary record");  
          System.out.println("7....go to office page");
           System.out.println("enter your choice");
           ch=s1.nextInt();
           switch(ch){
               case 1
                       :   Attdeance_teacher obj5= new Attdeance_teacher(con, s1);
                       break;
               case 2:
                       view_techer obj= new view_techer(con,s1);
                   break;
                   case 3:
                          add_techer obj1= new add_techer(con,s1);
                          break;
                   case 4:
                             update_techer obj2= new update_techer(con,s1);
                             break;
                   case 5:
                            delete_techer();
                   case 6:
                teacher_salary_record obj6 = new teacher_salary_record(con,s1);
                      break;
                         
                   case 7:
                            office_detail obj4 = new office_detail(con,s1);
           }
    }

    public  void delete_techer() {
        try {
            System.out.println("Enter techer id no whose record you want to delete:");
            id = s1.nextInt();

            st = con.prepareStatement("DELETE FROM teacher WHERE teacher_id = ?");
            st.setInt(1,id);

            int i = st.executeUpdate();

            if (i > 0) {
                System.out.println("Record Deleted Successfully ✅");
            } else {
                System.out.println("Record Not Found ❌");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }

        techer_record();
    }

   
    }

   
    

