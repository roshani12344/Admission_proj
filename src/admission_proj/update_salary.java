package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class update_salary {

    Connection con;
    Scanner s1;
    PreparedStatement ps;

    int tid, ch;
    String month, value, col;

    public update_salary(Connection con, Scanner s1) {

        this.con = con;
        this.s1 = s1;

        update();
    }

    public void update() {

        try {

            System.out.println("Enter Teacher ID:");
            tid = s1.nextInt();

            System.out.println("Enter Month:");
            month = s1.next();

            System.out.println("1... Update Salary");
            System.out.println("2... Update Status");
            System.out.println("3... Update Month");

            ch = s1.nextInt();

            switch (ch) {

                case 1:
                    col = "salary";
                    System.out.println("Enter new salary:");
                    value = s1.next();
                    break;

                case 2:
                    col = "status";
                    System.out.println("Enter new status:");
                    value = s1.next();
                    break;

                case 3:
                    col = "month";
                    System.out.println("Enter new month:");
                    value = s1.next();
                    break;

                default:
                    System.out.println("Invalid Choice");
                    return;
            }

            ps = con.prepareStatement(
                    "UPDATE teacher_salary SET " + col + "=? WHERE teacher_id=? AND month=?"
            );

            ps.setString(1, value);
            ps.setInt(2, tid);
            ps.setString(3, month);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Salary Record Updated Successfully ✅");
            } else {
                System.out.println("Update Failed ❌");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }

        new teacher_salary_record(con, s1);
    }
}