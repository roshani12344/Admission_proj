package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class update_staff_salary {

    Connection con;
    Scanner s1;
    PreparedStatement ps;

    int sid, ch;
    String month, value, col;

    public update_staff_salary(Connection con, Scanner s1) {

        this.con = con;
        this.s1 = s1;

        update();
    }

    public void update() {

        try {

            System.out.println("Enter Staff ID:");
            sid = s1.nextInt();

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
                    "UPDATE staff_salary SET " + col + "=? WHERE staff_id=? AND month=?"
            );

            ps.setString(1, value);
            ps.setInt(2, sid);
            ps.setString(3, month);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Staff Salary Updated Successfully ✅");
            } else {
                System.out.println("Update Failed ❌");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }

        new staff_salary_record(con, s1);
    }
}