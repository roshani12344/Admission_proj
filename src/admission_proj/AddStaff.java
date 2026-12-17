package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class AddStaff {
String role;
 String department;
Connection con;
    Scanner s1;
    PreparedStatement ps;
    ResultSet rs;
    String name,email,phone,address,hireDate,status ;
            double salary;
    public AddStaff(Connection con, Scanner s1) {
      this.con=con;
      this.s1=s1;
      add_staf();
    }
      
     public void add_staf(){
        try {

            System.out.println("\n========== STAFF DETAILS ==========");
             s1.nextLine();
            System.out.print("Enter Staff Name: ");
            name = s1.nextLine();
            System.out.println("\nSelect Role:");
            System.out.println("1.  Lab Assistant");
            System.out.println("2. Receptionist");
            System.out.println("3. Accountant");
            System.out.print("Enter Choice: ");
            role= s1.nextLine();

            
          
            System.out.println("\nSelect Department:");
            System.out.println("1. Office");
            System.out.println("2. Accounts");
            System.out.print("Enter Choice: ");
            department = s1.nextLine();

            
          
            System.out.print("Enter Email: ");
             email = s1.next();

            System.out.print("Enter Phone No: ");
            phone = s1.next();

            System.out.print("Enter Address: ");
             address = s1.next();

            System.out.print("Enter Hire Date (YYYY-MM-DD): ");
           hireDate = s1.next();

            System.out.print("Enter Salary: ");
            salary = s1.nextDouble();

            System.out.print("Enter Status (Active/Inactive): ");
            status  = s1.next();

        
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO staff(name, role, department, email_id, phone_no, address, hire_date, salary, status) VALUES(?,?,?,?,?,?,?,?,?)"
            );

            ps.setString(1, name);
            ps.setString(2, role);
            ps.setString(3, department);
            ps.setString(4, email);
            ps.setString(5, phone);
            ps.setString(6, address);
            ps.setString(7, hireDate);
            ps.setDouble(8, salary);
            ps.setString(9, status);

            int i = ps.executeUpdate();

            if (i > 0)
                System.out.println("\n Staff Added Successfully!");
            else
                System.out.println("\n Staff Not Added!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        office_detail obj= new office_detail(con,s1);
    }
}
