package admission_proj;

import java.sql.Connection;
import java.util.Scanner;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class update_record {

    Connection con;
    Scanner s1;
    int roll;
    String name, col_n;
    ResultSet rs;
    PreparedStatement ps;
    int ch;

    public update_record(Connection con, Scanner s1) {
        this.s1 = s1;
        this.con = con;
        update_reco();
    }

    public void update_reco() {

        try {

            System.out.println("Enter Roll no whose record u want to update");
            roll = s1.nextInt();

            ps = con.prepareStatement("select * from stud_from where id=?");
            ps.setInt(1, roll);
            rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Roll no = " + rs.getInt("id"));
                System.out.println("Name = " + rs.getString("name"));
                System.out.println("Course = " + rs.getString("cname"));
                System.out.println("Father Name = " + rs.getString("father_name"));
                System.out.println("Email = " + rs.getString("email"));
                System.out.println("Phone = " + rs.getString("phone"));
                System.out.println("Address = " + rs.getString("address"));
                System.out.println("Gender = " + rs.getString("gender"));
                System.out.println("DOB = " + rs.getString("dob"));
                System.out.println("Aadhar No = " + rs.getString("Aadhar_no"));

                System.out.println("\nWhich column you want to update?");
                System.out.println("1... Name");
                System.out.println("2... Course Name");
                System.out.println("3... Email");
                System.out.println("4... Phone");
                System.out.println("5... Address");
                System.out.println("6... Gender");
                System.out.println("7... Date of Birth");
                System.out.println("8... Aadhar card no");
                System.out.println("9... Back");

                ch = s1.nextInt();

                switch (ch) {

                    case 1:
                        col_n = "name";
                        System.out.println("Enter new name:");
                        name = s1.next();
                        break;

                    case 2:
                        col_n = "cname";
                        System.out.println("Enter new course name:");
                        name = s1.next();
                        break;

                    case 3:
                        col_n = "email";
                        System.out.println("Enter new email:");
                        name = s1.next();
                        break;

                    case 4:
                        col_n = "phone";
                        System.out.println("Enter new phone:");
                        name = s1.next();
                        break;

                    case 5:
                        col_n = "address";
                        System.out.println("Enter new address:");
                        s1.nextLine();
                        name = s1.nextLine();
                        break;

                    case 6:
                        col_n = "gender";
                        System.out.println("Enter new gender:");
                        name = s1.next();
                        break;

                    case 7:
                        col_n = "dob";
                        System.out.println("Enter new date of birth:");
                        name = s1.next();
                        break;

                    case 8:
                        col_n = "Aadhar_no";
                        System.out.println("Enter new aadhar card no:");
                        name = s1.next();
                        break;

                    case 9:
                        new student_record(con, s1);
                        return;

                    default:
                        System.out.println("Invalid Choice ❌");
                        return;
                }

                ps = con.prepareStatement("UPDATE stud_from SET " + col_n + "=? WHERE id=?");
                ps.setString(1, name);
                ps.setInt(2, roll);

                int i = ps.executeUpdate();

                if (i > 0) {
                    System.out.println("Record Updated Successfully ✅");
                } else {
                    System.out.println("Update Failed ❌");
                }

            } else {
                System.out.println("Student Not Found ❌");
            }

        } catch (Exception ee) {
            System.out.println("Error =" + ee);
        }

        new student_record(con, s1);
    }
}