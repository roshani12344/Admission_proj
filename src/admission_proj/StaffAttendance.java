package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class StaffAttendance {

    Connection con;
    Scanner s1;
    PreparedStatement ps;
    ResultSet rs;

    public StaffAttendance(Connection con, Scanner s1) {
        this.con = con;
        this.s1 = s1;
        attendance_menu();
    }

    public void attendance_menu() {

        System.out.println("\n===== STAFF ATTENDANCE =====");
        System.out.println("1. Mark Attendance");
        System.out.println("2. View Attendance");
        System.out.print("Enter Choice: ");

        int ch = s1.nextInt();

        switch (ch) {
            case 1:
                markAttendance();
                break;

            case 2:
                viewAttendance();
                break;
        }
    }

   
    public void markAttendance() {

        try {

            System.out.print("Enter Staff ID: ");
            int id = s1.nextInt();
            s1.nextLine();

            System.out.println("Enter Status (Present / Absent)");
            String status = s1.nextLine();

            ps = con.prepareStatement(
            "INSERT INTO staff_attendance(staff_id,status,date) VALUES(?,?,CURDATE())"
            );

            ps.setInt(1, id);
            ps.setString(2, status);

            ps.executeUpdate();

            System.out.println("Attendance Marked Successfully");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

  
    public void viewAttendance() {

        try {

            ps = con.prepareStatement(
            "SELECT s.staff_id, s.name, s.role, a.status, a.date " +
            "FROM staff s JOIN staff_attendance a " +
            "ON s.staff_id = a.staff_id"
            );

            rs = ps.executeQuery();

            System.out.println("\nID | Name | Role | Status | Date");
            System.out.println("--------------------------------------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("staff_id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("role") + " | " +
                        rs.getString("status") + " | " +
                        rs.getString("date")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}