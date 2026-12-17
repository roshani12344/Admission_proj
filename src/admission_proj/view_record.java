package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

class view_record {

    Connection con;
    Scanner s1;
    PreparedStatement ps;
    ResultSet rs;

    public view_record(Connection con, Scanner s1) {
        this.con = con;
        this.s1 = s1;
        show_all_rec();
    }

    public void show_all_rec() {
        try {
           
            ps = con.prepareStatement(
                    "SELECT id, name, father_name, email, phone, address, gender, Aadhar_no,batch,classes,fess,cname FROM stud_from"
            );

            rs = ps.executeQuery();

            System.out.println("\n==============================================");
            System.out.println("              STUDENT RECORD                  ");
            System.out.println("==============================================");

            while (rs.next()) {
                System.out.println("-------------------------------------------");
                System.out.println("Roll No       = " + rs.getInt("id"));
                System.out.println("Name         = " + rs.getString("name"));
                System.out.println("Father Name  = " + rs.getString("father_name"));
                System.out.println("Email        = " + rs.getString("email"));
                System.out.println("Phone        = " + rs.getString("phone"));
                System.out.println("Address      = " + rs.getString("address"));
                System.out.println("Gender       = " + rs.getString("gender"));
                System.out.println("Aadhar No    = " + rs.getString("Aadhar_no"));
                  System.out.println("batch         =" + rs.getString("batch"));
                System.out.println("classes       ="+ rs.getString("classes"));
                System.out.println("Fees         = " + rs.getInt("fess"));
                 System.out.println("Course       = " + rs.getString("cname"));
                System.out.println("-------------------------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }

        
        new student_record(con, s1);
    }
}