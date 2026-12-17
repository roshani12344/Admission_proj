package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class delete_salary {

    Connection con;
    Scanner s1;
    PreparedStatement ps;

    int tid;
    String month;

    public delete_salary(Connection con, Scanner s1) {

        this.con = con;
        this.s1 = s1;

        delete();
    }

    public void delete() {

        try {

            System.out.println("Enter Teacher ID:");
            tid = s1.nextInt();

            System.out.println("Enter Month:");
            month = s1.next();

            ps = con.prepareStatement(
                    "DELETE FROM teacher_salary WHERE teacher_id=? AND month=?"
            );

            ps.setInt(1, tid);
            ps.setString(2, month);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Record Deleted Successfully");
            } else {
                System.out.println("Record Not Found");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }

        new teacher_salary_record(con, s1);
    }
}