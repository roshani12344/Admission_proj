package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class attdeance_rec {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    Scanner s1;

    public attdeance_rec(Connection con, Scanner s1) {
        this.con = con;
        this.s1 = s1;
        menu();
    }

    public void menu() {

        int choice;

        do {

            System.out.println("\n===== ATTENDANCE MENU =====");
            System.out.println("1. Mark Attendance");
            System.out.println("2. View Attendance");
            System.out.println("3. Back to Student Panel");
            System.out.print("Enter choice: ");

            choice = s1.nextInt();

            switch (choice) {

                case 1:
                    markAttendance();
                    break;

                case 2:
                    viewAttendance();
                    break;

                case 3:
                    System.out.println("Returning to Student Panel...");
                    new student_record(con, s1);
                    return;

                default:
                    System.out.println("Invalid Choice ");
            }

        } while (true);
    }

    // MARK ATTENDANCE
    public void markAttendance() {

        try {

            System.out.print("Enter Student ID: ");
            int studentId = s1.nextInt();

            s1.nextLine();

            System.out.print("Enter Status (Present/Absent): ");
            String status = s1.nextLine();

            ps = con.prepareStatement(
                    "INSERT INTO attendance(student_id, status, date) VALUES (?, ?, CURDATE())"
            );

            ps.setInt(1, studentId);
            ps.setString(2, status);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Attendance Marked Successfully ");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
    }

    // VIEW ATTENDANCE
  public void viewAttendance() {

    try {

        ps = con.prepareStatement(
        "SELECT s.id , s.name, a.status, a.date " +
        "FROM stud_from s " +
        "LEFT JOIN attendance a ON s.id = a.student_id"
        );


        rs = ps.executeQuery();

        System.out.println("\n===== ATTENDANCE RECORD =====");

        while (rs.next()) {

            System.out.println("--------------------------------");
            System.out.println("id      : " + rs.getInt("id"));
            System.out.println("Name    : " + rs.getString("name"));

            String status = rs.getString("status");

            if (status == null) {
                System.out.println("Attendance : Not Marked");
            } else {
                System.out.println("Status : " + status);
                System.out.println("Date   : " + rs.getDate("date"));
            }

            System.out.println("--------------------------------");
        }
      
          
    } catch (Exception e) {
        System.out.println("Error = " + e);
    }
      new student_record(con, s1);
  }
}