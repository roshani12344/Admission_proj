package admission_proj;

import java.sql.Connection;
import java.util.Scanner;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class update_techer {

    Connection con;
    Scanner s1;
    int tid;
    String value, col_n;
    ResultSet rs;
    PreparedStatement ps;
    int ch;

    public update_techer(Connection con, Scanner s1) {
        this.s1 = s1;
        this.con = con;
        update_teach();
    }

    public void update_teach() {

        try {

            System.out.println("Enter Teacher ID whose record you want to update");
            tid = s1.nextInt();

            ps = con.prepareStatement("select * from teacher where teacher_id=?");
            ps.setInt(1, tid);
            rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Teacher ID = " + rs.getInt("teacher_id"));
                System.out.println("Name = " + rs.getString("name"));
                System.out.println("Department = " + rs.getString("department"));
                System.out.println("Email = " + rs.getString("email_id"));
                System.out.println("Phone = " + rs.getString("phone_no"));
                System.out.println("Address = " + rs.getString("address"));
                System.out.println("Joining Date = " + rs.getString("hire_date"));
                System.out.println("Salary = " + rs.getDouble("salary"));

                System.out.println("\nWhich column you want to update?");
                System.out.println("1... Name");
                System.out.println("2... Department");
                System.out.println("3... Email");
                System.out.println("4... Phone");
                System.out.println("5... Address");
                System.out.println("6... Joining Date");
                System.out.println("7... Salary");
                System.out.println("8... Back");

                ch = s1.nextInt();

                switch (ch) {

                    case 1:
                        col_n = "name";
                        System.out.println("Enter new name:");
                        value = s1.next();
                        break;

                    case 2:
                        col_n = "department";
                        System.out.println("Enter new department:");
                        value = s1.next();
                        break;

                    case 3:
                        col_n = "email_id";
                        System.out.println("Enter new email:");
                        value = s1.next();
                        break;

                    case 4:
                        col_n = "phone_no";
                        System.out.println("Enter new phone:");
                        value = s1.next();
                        break;

                    case 5:
                        col_n = "address";
                        System.out.println("Enter new address:");
                        s1.nextLine();
                        value = s1.nextLine();
                        break;

                    case 6:
                        col_n = "joining_date";
                        System.out.println("Enter new joining date:");
                        value = s1.next();
                        break;

                    case 7:
                        col_n = "salary";
                        System.out.println("Enter new salary:");
                        value = s1.next();
                        break;

                    case 8:
                        new TeacherDetails(con, s1);
                        return;

                    default:
                        System.out.println("Invalid Choice");
                        return;
                }

                ps = con.prepareStatement("UPDATE teacher SET " + col_n + "=? WHERE teacher_id=?");
                ps.setString(1, value);
                ps.setInt(2, tid);

                int i = ps.executeUpdate();

                if (i > 0) {
                    System.out.println("Teacher Record Updated Successfully");
                } else {
                    System.out.println("Update Failed");
                }

            } else {
                System.out.println("Teacher Not Found");
            }

        } catch (Exception ee) {
            System.out.println("Error =" + ee);
        }

        new TeacherDetails(con, s1);
    }
}