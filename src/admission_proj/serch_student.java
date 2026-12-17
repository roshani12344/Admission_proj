package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class serch_student {

    Connection con;
    Scanner s1;
    PreparedStatement ps;
    ResultSet rs;
    int ch;

    public serch_student(Connection con, Scanner s1) {
        this.con = con;
        this.s1 = s1;
        searchMenu();
    }

    public void searchMenu() {

        System.out.println("\n========= SEARCH STUDENT =========");
        System.out.println("1. Search by Roll No");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Course");
        System.out.println("4. Search by Phone");
        System.out.println("5. Back");
        System.out.print("Enter Choice: ");
        ch = s1.nextInt();
        s1.nextLine();

        switch (ch) {

            case 1:
                searchById();
                break;

            case 2:
                searchByName();
                break;

            case 3:
                searchByCourse();
                break;

            case 4:
                searchByPhone();
                break;

            case 5:
                new student_record(con, s1);
                break;

            default:
                System.out.println("Invalid Choice ❌");
        }
    }

   
    public void searchById() {
        try {
            System.out.print("Enter Roll No: ");
            int id = s1.nextInt();

            ps = con.prepareStatement("SELECT * FROM Stud_from WHERE id=?");
            ps.setInt(1, id);
            rs = ps.executeQuery();

            displayResult();

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
    }

 
    public void searchByName() {
        try {
            System.out.print("Enter Name: ");
            String name = s1.nextLine();

            ps = con.prepareStatement("SELECT * FROM Stud_from WHERE name=?");
            ps.setString(1, name);
            rs = ps.executeQuery();

            displayResult();

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
    }

    
    public void searchByCourse() {
        try {
            System.out.print("Enter Course Name: ");
            String cname = s1.nextLine();

            ps = con.prepareStatement("SELECT * FROM Stud_from WHERE cname=?");
            ps.setString(1, cname);
            rs = ps.executeQuery();

            displayResult();

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
    }

    
    public void searchByPhone() {
        try {
            System.out.print("Enter Phone Number: ");
            String phone = s1.nextLine();

            ps = con.prepareStatement("SELECT * FROM Stud_from WHERE phone=?");
            ps.setString(1, phone);
            rs = ps.executeQuery();

            displayResult();

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
    }

   
    public void displayResult() {

        try {

            if (rs.next()) {

                System.out.println("\n----- Student Found -----");
                System.out.println("Roll No : " + rs.getInt("id"));
                System.out.println("Name    : " + rs.getString("name"));
                System.out.println("Course  : " + rs.getString("cname"));
                System.out.println("Fees    : " + rs.getInt("fess"));
                System.out.println("Phone   : " + rs.getString("phone"));
                System.out.println("--------------------------");

            } else {
                System.out.println("No Record Found ❌");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }

        new student_record(con, s1);
    }
}