package admission_proj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class add_teacher_salary {

    Connection con;
    Scanner s1;
    PreparedStatement ps;

    int id;
    double salary;
    String month,status;

    add_teacher_salary(Connection con, Scanner s1) {

        this.con = con;
        this.s1 = s1;
        insert();
    }

    public void insert() {

        try{

            System.out.println("Enter Teacher ID:");
            id = s1.nextInt();

            System.out.println("Enter Month:");
            month = s1.next();

            System.out.println("Enter Salary:");
            salary = s1.nextDouble();

            System.out.println("Enter Status (Paid/NotPaid):");
            status = s1.next();

            ps = con.prepareStatement(
            "INSERT INTO teacher_salary(teacher_id,month,salary,status) VALUES(?,?,?,?)");

            ps.setInt(1,id);
            ps.setString(2,month);
            ps.setDouble(3,salary);
            ps.setString(4,status);

            int i = ps.executeUpdate();

            if(i>0)
                System.out.println("Salary Record Inserted Successfully");
            else
                System.out.println("Insert Failed");

        }catch(Exception e){
            System.out.println("Error = "+e);
        }

        new teacher_salary_record(con,s1);
    }
}