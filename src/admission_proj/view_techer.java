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
public class view_techer {
Connection con;
    Scanner s1;
    PreparedStatement ps;
    ResultSet rs;
    public view_techer(Connection con, Scanner s1) {
    this.s1=s1;
         this.con=con;
         record();
    
    }

   public void record() {
        try
        {
        ps=con.prepareStatement("select * from teacher");
        rs=ps.executeQuery();
        
        while(rs.next())
        { 
            System.out.println("-------------------------------");
         System.out.println("Teacher_id = "+rs.getInt(1));
            System.out.println("name is = "+rs.getString(2));
            System.out.println("department = "+rs.getString(3));
             System.out.println("Email_id = "+rs.getString(4));
            System.out.println("Phone_no = "+rs.getString(5));
            System.out.println("Address = "+rs.getString(6));
            System.out.println("joing date = "+rs.getString(7));
             System.out.println("salary= "+rs.getDouble(8));
             System.out.println("----------------------------------");
         
            
        }
        }
        catch(Exception e)
        {
            System.out.println("error ="+e);
        }
        TeacherDetails obj= new TeacherDetails (con,s1);
    }
}

    


        
    

