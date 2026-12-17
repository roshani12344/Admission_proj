/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admission_proj;

import java.sql.Connection;
import java.util.Scanner;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
/**
 *
 * @author PriyaShukla
 */
public class add_techer {
     Connection con;
    Scanner s1;
    PreparedStatement ps;
    ResultSet rs;
    String name,department,email_id,phone_no,hire_dt,address ;
    double salary;
    int id,i;
    
 public add_techer(Connection con, Scanner s1) {
   this.s1=s1;
         this.con=con;
         add_record();
    
    
    }

    public void add_record() {
      System.out.println("enter teacher_id");
      id=s1.nextInt();
        s1.nextLine();
       System.out.println("Teacher name");
       name=s1.nextLine();
       System.out.println("enter your department ");
       department=s1.nextLine();
       System.out.println("enter your email id");
       email_id=s1.nextLine();
       System.out.println("enter your phone number ");
       phone_no=s1.nextLine();
       System.out.println("enter your Aadress");
       address=s1.nextLine();
       System.out.println("enter your joing date");
       hire_dt=s1.nextLine();
       System.out.println("enter salary");
       salary= s1.nextDouble();
       s1.nextLine();
       Added();
    }

    public void Added() {
     try {

            ps = con.prepareStatement(
                    "insert into teacher values(?,?,?,?,?,?,?,?)"
            );
            ps.setInt(1,id);
            ps.setString(2, name);
            ps.setString(3,department);
            ps.setString(4, email_id);
            ps.setString(5, phone_no);
            ps.setString(6, address);
            ps.setString(7, hire_dt);
            ps.setDouble(8, salary);
         i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Record Inserted Successfully");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }

        TeacherDetails obj= new TeacherDetails(con, s1);
    }
}
    
    
    

