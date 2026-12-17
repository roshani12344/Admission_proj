package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteStaff {
Connection con;
     Scanner s1;
      PreparedStatement ps;

    public DeleteStaff(Connection con, Scanner s1) {
    this.con=con;
   this.s1=s1;
delet_staff();
  }
  public void delet_staff(){

        try {
            System.out.print("Enter Staff ID to Delete: ");
            int id = s1.nextInt();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM staff WHERE staff_id=?"
            );

            ps.setInt(1, id);

            int i = ps.executeUpdate();

            if (i > 0)
                System.out.println("Staff Deleted Successfully ✅");
            else
                System.out.println("Staff Not Found ❌");

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
    }
}