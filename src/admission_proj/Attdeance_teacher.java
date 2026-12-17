/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admission_proj;

import java.sql.Connection;
import java.util.Scanner;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


/**
 *
 * @author PriyaShukla
 */
public class Attdeance_teacher {
 PreparedStatement ps;
    ResultSet rs;
    Connection con;
    Scanner s1;

    public Attdeance_teacher(Connection con, Scanner s1) {
        this.con = con;
        this.s1 = s1;
        menu();
    }

    public void menu() {
        System.out.println("1. Mark Attendance");
        System.out.println("2. View Attendance");
        int choice = s1.nextInt();

        switch(choice) {
            case 1:
                markAttendance();
                break;
            case 2:
                viewAttendance();
                break;
            default:
                System.out.println("Invalid Choice");
        }
    }

    public void markAttendance() {
        try {
            System.out.print("Enter Teacher ID: ");
            int id = s1.nextInt();

            System.out.print("Enter Status (Present/Absent): ");
            String status = s1.next();

            String query = "INSERT INTO teacher_attendance (teacher_id, status) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, status);

            ps.executeUpdate();
            System.out.println("Attendance Marked Successfully ✅");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
        public void viewAttendance() {
        try {
            String query = "SELECT t.teacher_id, t.name, t.department, a.status, a.attendance_date "
                    + "FROM teacher_attendance a "
                    + "JOIN teacher t ON a.teacher_id = t.teacher_id";

            PreparedStatement ps = con.prepareStatement(query);
            java.sql.ResultSet rs = ps.executeQuery();

            System.out.println("----- Teacher Attendance -----");

            while(rs.next()) {
                System.out.println(
                        rs.getInt("teacher_id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("department") + " | " +
                        rs.getString("status") + " | " +
                        rs.getDate("attendance_date")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
        Attdeance_teacher obj= new Attdeance_teacher(con,s1);
    }
}
    
    

