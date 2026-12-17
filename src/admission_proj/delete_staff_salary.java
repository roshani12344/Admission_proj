package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class delete_staff_salary {

    Connection con;
    Scanner s1;
    PreparedStatement ps;

    int sid;
    String month;

    public delete_staff_salary(Connection con, Scanner s1) {

        this.con = con;
        this.s1 = s1;

        delete();
    }

    public void delete() {

        try {

            System.out.println("Enter Staff ID:");
            sid = s1.nextInt();

            System.out.println("Enter Month to delete:");
            month = s1.next();

            ps = con.prepareStatement(
                    "DELETE FROM staff_salary WHERE staff_id=? AND month=?"
            );

            ps.setInt(1, sid);
            ps.setString(2, month);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Staff Salary Deleted Successfully ✅");
            } else {
                System.out.println("Record Not Found ❌");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }

        new staff_salary_record(con, s1);
    }
}