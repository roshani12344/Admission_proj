package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class insert_staff_salary {

    Connection con;
    Scanner s1;
    PreparedStatement ps;

    int sid;
    String month, status;
    double salary;

    public insert_staff_salary(Connection con, Scanner s1) {

        this.con = con;
        this.s1 = s1;

        insert();
    }

    public void insert() {

        try {

            System.out.println("Enter Staff ID:");
            sid = s1.nextInt();

            System.out.println("Enter Month:");
            month = s1.next();

            System.out.println("Enter Salary:");
            salary = s1.nextDouble();

            System.out.println("Enter Status (Paid / Pending):");
            status = s1.next();

            ps = con.prepareStatement(
                    "INSERT INTO staff_salary(staff_id,month,salary,status) VALUES(?,?,?,?)"
            );

            ps.setInt(1, sid);
            ps.setString(2, month);
            ps.setDouble(3, salary);
            ps.setString(4, status);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Staff Salary Added Successfully ✅");
            } else {
                System.out.println("Insert Failed ❌");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }

        new staff_salary_record(con, s1);
    }
}