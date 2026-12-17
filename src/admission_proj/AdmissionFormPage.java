package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AdmissionFormPage {

    Connection con;
    PreparedStatement ps;
    Scanner s1;

    String cname, fess;
    int i, ch;

    String name, father_name, email, phone, classes;
    String address, gender, dob, aadhar_no, batch;

    public AdmissionFormPage(Connection con, Scanner s1, String cname, String fess) {

        this.con = con;
        this.s1 = s1;
        this.cname = cname;
        this.fess = fess;

        form();
    }

    public void form() {

        s1.nextLine();

        System.out.println("Enter name:");
        name = s1.nextLine();

        System.out.println("Enter Father name:");
        father_name = s1.nextLine();

        System.out.println("Enter Email:");
        email = s1.nextLine();

        System.out.println("Enter Phone number:");
        phone = s1.nextLine();

        System.out.println("Enter Address:");
        address = s1.nextLine();

        System.out.println("Enter Gender:");
        gender = s1.nextLine();

        System.out.println("Enter Date of Birth:");
        dob = s1.nextLine();

        System.out.println("Enter Aadhar Card No:");
        aadhar_no = s1.nextLine();

        System.out.println("Enter batch timing:");
        System.out.println("1. Morning Batch (9:00-11:00)");
        System.out.println("2. Afternoon Batch (14:00-16:00)");
        System.out.println("3. Evening Batch (17:00-19:00)");
        batch = s1.nextLine();

        System.out.println("Classes (Offline / Online):");
        classes = s1.nextLine();

        saveRec();
    }

    public void saveRec() {

        try {

            ps = con.prepareStatement(
                    "INSERT INTO stud_from (name,father_name,email,phone,address,gender,dob,aadhar_no,batch,classes,fess,cname) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)"
            );

            ps.setString(1, name);
            ps.setString(2, father_name);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, address);
            ps.setString(6, gender);
            ps.setString(7, dob);
            ps.setString(8, aadhar_no);
            ps.setString(9, batch);
            ps.setString(10, classes);
            ps.setString(11, fess);
            ps.setString(12, cname);

            i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Record Inserted Successfully");
                login();
            }

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
    }

    public void login() {

        System.out.println("1... Go to Login Page");
        System.out.println("2... Logout");
        System.out.println("Enter your choice:");

        ch = s1.nextInt();

        switch (ch) {

            case 1:
                loginpage obj = new loginpage(con, s1);
                break;

            case 2:
                System.out.println("Logout Successfully");
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}