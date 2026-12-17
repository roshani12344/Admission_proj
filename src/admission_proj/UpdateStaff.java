package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class UpdateStaff {

    Connection con;
    Scanner s1;
    PreparedStatement ps;
    ResultSet rs;

    int id;
    String col_n, value;
    int ch;

    public UpdateStaff(Connection con, Scanner s1) {
        this.con = con;
        this.s1 = s1;
        update_staff();
    }

    public void update_staff() {

        try {

            System.out.print("Enter Staff ID whose record you want to update: ");
            id = s1.nextInt();

            ps = con.prepareStatement("SELECT * FROM staff WHERE staff_id=?");
            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n===== STAFF DETAILS =====");
                System.out.println("ID = " + rs.getInt("staff_id"));
                System.out.println("Name = " + rs.getString("name"));
                System.out.println("Role = " + rs.getString("role"));
                System.out.println("Department = " + rs.getString("department"));
                System.out.println("Email = " + rs.getString("email_id"));
                System.out.println("Phone = " + rs.getString("phone_no"));
                System.out.println("Address = " + rs.getString("address"));
                System.out.println("Hire Date = " + rs.getString("hire_date"));
                System.out.println("Salary = " + rs.getDouble("salary"));
                System.out.println("Status = " + rs.getString("status"));

                System.out.println("\nWhich field you want to update?");
                System.out.println("1... Name");
                System.out.println("2... Role");
                System.out.println("3... Department");
                System.out.println("4... Email");
                System.out.println("5... Phone");
                System.out.println("6... Address");
                System.out.println("7... Hire Date");
                System.out.println("8... Salary");
                System.out.println("9... Status");
                System.out.println("10... Back");

                System.out.print("Enter your choice: ");
                ch = s1.nextInt();

                switch (ch) {

                    case 1:
                        col_n = "name";
                        System.out.print("Enter new name: ");
                        value = s1.next();
                        break;

                    case 2:
                        col_n = "role";
                        System.out.print("Enter new role: ");
                          System.out.println("1.  Lab Assistant");
                           System.out.println("2. Receptionist");
                        System.out.println("3. Accountant");
                        value = s1.next();
                        break;

                    case 3:
                        col_n = "department";
                        System.out.print("Enter new department: ");
                         System.out.println("1. Office");
                          System.out.println("2. Accounts");
                        value = s1.next();
                        break;

                    case 4:
                        col_n = "email_id";
                        System.out.print("Enter new email: ");
                        value = s1.next();
                        break;

                    case 5:
                        col_n = "phone_no";
                        System.out.print("Enter new phone: ");
                        value = s1.next();
                        break;

                    case 6:
                        col_n = "address";
                        System.out.print("Enter new address: ");
                        s1.nextLine();
                        value = s1.nextLine();
                        break;

                    case 7:
                        col_n = "hire_date";
                        System.out.print("Enter new hire date (YYYY-MM-DD): ");
                        value = s1.next();
                        break;

                    case 8:
                        col_n = "salary";
                        System.out.print("Enter new salary: ");
                        value = s1.next();
                        break;

                    case 9:
                        col_n = "status";
                        System.out.print("Enter new status: ");
                        value = s1.next();
                        break;

                    case 10:
                        return;

                    default:
                        System.out.println("Invalid Choice ❌");
                        return;
                }

                ps = con.prepareStatement("UPDATE staff SET " + col_n + "=? WHERE staff_id=?");

                ps.setString(1, value);
                ps.setInt(2, id);

                int i = ps.executeUpdate();

                if (i > 0) {
                    System.out.println("✅ Staff Record Updated Successfully!");
                } else {
                    System.out.println("❌ Update Failed!");
                }

            } else {
                System.out.println("❌ Staff ID Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
    }
}