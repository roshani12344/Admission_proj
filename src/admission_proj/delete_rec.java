package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class delete_rec {

    int id;
    Connection con;
    Scanner s1;
    PreparedStatement ps;

    public delete_rec(Connection con, Scanner s1) {
        this.con = con;
        this.s1 = s1;
        deleteRec();
    }

    public void deleteRec() {

        try {

            System.out.println("Enter Roll No whose record you want to delete:");
            id = s1.nextInt();

            // first delete attendance record
            ps = con.prepareStatement("DELETE FROM attendance WHERE student_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();

            // then delete student record
            ps = con.prepareStatement("DELETE FROM stud_from WHERE id=?");
            ps.setInt(1, id);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Record Deleted Successfully ✅");
            } else {
                System.out.println("Record Not Found ❌");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }

        menu();
    }

    public void menu() {

        int ch;

        System.out.println("1.... Go To Menu Page");
        System.out.println("2.... Logout");
        System.out.println("Enter choice:");

        ch = s1.nextInt();

        switch (ch) {

            case 1:
                new menu(con, s1);
                break;

            case 2:
                new loginpage(con, s1);
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}