package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class fess_rec {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    Scanner s1;

    public fess_rec(Connection con, Scanner s1) {
        this.con = con;
        this.s1 = s1;
        menu();
    }

    public void menu() {

        int choice;

        do {
            System.out.println("\n===== FEES MENU =====");
            System.out.println("1. Insert Fees");
            System.out.println("2. View Fees");
            System.out.println("3. Update Paid Fees");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = s1.nextInt();

            switch (choice) {
                case 1:
                    insertFees();
                    break;
                case 2:
                    viewFees();
                    break;
                case 3:
                    updatePaidFees();
                    break;
                case 4:
                    System.out.println("Exiting Fees Menu...");
                    break;
                default:
                    System.out.println("Invalid Choice ");
            }

        } while (choice != 4);
    }

    public void insertFees() {

        try {
            System.out.print("Enter Student ID: ");
            int studentId = s1.nextInt();
             
            System.out.print("Enter Total Fees: ");
            double total = s1.nextDouble();

            System.out.print("Enter Paid Fees: ");
            double paid = s1.nextDouble();

            if (paid > total) {
                System.out.println("Paid amount cannot be greater than total ");
                
            }

            double pending = total - paid;

            ps = con.prepareStatement(
                "INSERT INTO fees (student_id, total_fees, paid_fees, pending_fees) VALUES (?,?,?,?)"
            );

            ps.setInt(1, studentId);
            ps.setDouble(2, total);
            ps.setDouble(3, paid);
            ps.setDouble(4, pending);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Fees Inserted Successfully ");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
    }

   
    public void viewFees() {

        try {

            ps = con.prepareStatement(
                "SELECT s.id, s.name, s.phone, " +
                "f.total_fees, f.paid_fees, f.pending_fees " +
                "FROM stud_from s LEFT JOIN fees f " +
                "ON s.id = f.student_id"
            );

            rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("--------------------------------");
                System.out.println("ID = " + rs.getInt("id"));
                System.out.println("Name = " + rs.getString("name"));
                System.out.println("Phone = " + rs.getString("phone"));

                double total = rs.getDouble("total_fees");

                if (rs.wasNull()) {
                    System.out.println("Fees Not Added Yet");
                } else {
                    System.out.println("Total Fees = " + total);
                    System.out.println("Paid Fees = " + rs.getDouble("paid_fees"));
                    System.out.println("Pending Fees = " + rs.getDouble("pending_fees"));
                }

                System.out.println("--------------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
    }

    public void updatePaidFees() {

        try {

            System.out.print("Enter Student ID: ");
            int studentId = s1.nextInt();

            ps = con.prepareStatement(
                "SELECT total_fees, paid_fees FROM fees WHERE student_id = ?"
            );
            ps.setInt(1, studentId);
            rs = ps.executeQuery();

            if (rs.next()) {

                double total = rs.getDouble("total_fees");
                double oldPaid = rs.getDouble("paid_fees");

                System.out.println("Total Fees = " + total);
                System.out.println("Already Paid = " + oldPaid);

                System.out.print("Enter New Paid Amount: ");
                double newPaid = s1.nextDouble();

                if ((oldPaid + newPaid) > total) {
                    System.out.println("Payment exceeds total fees ❌");
                    return;
                }

                double updatedPaid = oldPaid + newPaid;
                double pending = total - updatedPaid;

                ps = con.prepareStatement(
                    "UPDATE fees SET paid_fees=?, pending_fees=? WHERE student_id=?"
                );

                ps.setDouble(1, updatedPaid);
                ps.setDouble(2, pending);
                ps.setInt(3, studentId);

                int i = ps.executeUpdate();

                if (i > 0) {
                    System.out.println("Fees Updated Successfully ✅");
                    System.out.println("New Pending = " + pending);
                }

            } else {
                System.out.println("No Fees Record Found ❌");
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
        student_record obj= new  student_record(con,s1);
    }
}