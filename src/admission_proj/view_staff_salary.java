package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class view_staff_salary {

    Connection con;
    Scanner s1;
    PreparedStatement ps;
    ResultSet rs;

    public view_staff_salary(Connection con, Scanner s1) {

        this.con = con;
        this.s1 = s1;

        view();
    }

    public void view() {

        try {

            ps = con.prepareStatement(
            "SELECT s.staff_id, s.name, s.department, ss.month, ss.salary, ss.status " +
            "FROM staff s JOIN staff_salary ss ON s.staff_id = ss.staff_id"
            );

            rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("----------------------------");
                System.out.println("Staff ID = " + rs.getInt("staff_id"));
                System.out.println("Name = " + rs.getString("name"));
                System.out.println("Department = " + rs.getString("department"));
                System.out.println("Month = " + rs.getString("month"));
                System.out.println("Salary = " + rs.getDouble("salary"));
                System.out.println("Status = " + rs.getString("status"));
                System.out.println("----------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }

        new staff_salary_record(con, s1);
    }
}