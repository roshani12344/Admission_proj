package admission_proj;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Scanner;
import java.sql.PreparedStatement;

public class teacher_salary_view {

    Connection con;
    Scanner s1;
    PreparedStatement ps;
    ResultSet rs;

    teacher_salary_view(Connection con, Scanner s1) {

        this.con = con;
        this.s1 = s1;
        view_salary();
    }

    public void view_salary() {

        try {

            ps = con.prepareStatement(
            "SELECT t.teacher_id,t.name,t.department,s.month,s.salary,s.status "
            + "FROM teacher t JOIN teacher_salary s "
            + "ON t.teacher_id = s.teacher_id");

            rs = ps.executeQuery();

            while(rs.next())
            {

                System.out.println("----------------------------------");
                System.out.println("Teacher ID = "+rs.getInt("teacher_id"));
                System.out.println("Name = "+rs.getString("name"));
                System.out.println("Department = "+rs.getString("department"));
                System.out.println("Month = "+rs.getString("month"));
                System.out.println("Salary = "+rs.getDouble("salary"));
                System.out.println("Status = "+rs.getString("status"));
                System.out.println("----------------------------------");

            }

        }
        catch(Exception e)
        {
            System.out.println("Error = "+e);
        }

        new TeacherDetails(con,s1);
    }
}