package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SearchStaff {

    Connection con;
    Scanner s1;
    PreparedStatement ps;
    ResultSet rs;

    public SearchStaff(Connection con, Scanner s1) {
        this.con = con;
        this.s1 = s1;
        search_staff();
    }

    public void search_staff() {

        try {
            System.out.print("Enter Staff ID to Search: ");
            int id = s1.nextInt();

            ps = con.prepareStatement(
                "SELECT * FROM staff WHERE staff_id=?"
            );

            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n===== STAFF DETAILS =====");
                System.out.println("ID: " + rs.getInt("staff_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Role: " + rs.getString("role"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Email: " + rs.getString("email_id"));
                System.out.println("Phone: " + rs.getString("phone_no"));
                System.out.println("Address: " + rs.getString("address"));
                System.out.println("Hire Date: " + rs.getString("hire_date"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Status: " + rs.getString("status"));
            } else {
                System.out.println("❌ Staff Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }

        
        new StaffDetails(con, s1);
    }
}