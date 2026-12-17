package admission_proj;

import java.sql.Connection;
import java.util.Scanner;

public class teacher_salary_record {

    Connection con;
    Scanner s1;
    int ch;

    teacher_salary_record(Connection con, Scanner s1) {

        this.con = con;
        this.s1 = s1;
        menu();
    }

    public void menu() {

        System.out.println("===== TEACHER SALARY RECORD =====");
        System.out.println("1... Insert Salary Record");
        System.out.println("2... View Salary Record");
        System.out.println("3... Update Salary");
        System.out.println("4... Delete Salary");
        System.out.println("5... Back");
        System.out.println("Enter your choice:");

        ch = s1.nextInt();

        switch(ch)
        {
            case 1:
               add_teacher_salary obj= new add_teacher_salary(con,s1);
                break;

            case 2:
                new teacher_salary_view(con,s1);
                break;
             case 3:
                new update_salary(con, s1);
                break;
            case 4:
                  new delete_salary(con, s1);
               break;


            case 5:
                new TeacherDetails(con,s1);
                break;

            default:
                System.out.println("Invalid Choice");
                menu();
        }
         new TeacherDetails(con,s1);
    }
}