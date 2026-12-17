package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class ViewStaff {
 Connection con;
    Scanner s1;
    PreparedStatement ps;
    ResultSet rs;
    public ViewStaff(Connection con, Scanner s1) {
      this.con=con;
      this.s1=s1;
     view_staff();

}
    public void view_staff(){
  

        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM staff");

            System.out.println("\nID | Name       |  Role  | Department|Salary");

            while (rs.next()) {
          System.out.println("=================================================");
                System.out.println(
                  rs.getInt("staff_id")+               " | "        +
                  rs.getString("name") +        " | "      +
                  rs.getString("role") +           " | "     +
                  rs.getString("department") +      " | "  +
                  rs.getDouble("salary")
                );
           System.out.println("=================================================");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
        
    }
}