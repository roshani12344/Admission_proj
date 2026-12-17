package admission_proj;

import java.sql.Connection;
import java.util.Scanner;

public class student_record {

    Connection con;
    Scanner s1;
    int ch;

    public student_record(Connection con, Scanner s1) {
        this.con = con;
        this.s1 = s1;
        show_rec();
    }

    public void show_rec() {

        System.out.println("\n==================================");
        System.out.println("      STUDENT RECORD PANEL       ");
        System.out.println("==================================");

        System.out.println("1. View All Students");
        System.out.println("2. Search Student by ID");
        System.out.println("3. Fees Record");
        System.out.println("4. Attendance Record");
        System.out.println("5. Update Student Record");
        System.out.println("6. Delete Student Record");
        System.out.println("7. Back to Main Menu");
        System.out.println("0. Exit");

        System.out.print("Enter Your Choice: ");
        ch = s1.nextInt();

        switch (ch) {

            case 1: view_record obj=
                new view_record(con, s1);
                break;

            case 2:serch_student obj2= new serch_student(con,s1);
                break;

            case 3:fess_rec obj3= new fess_rec(con,s1);
                break;

            case 4:
                attdeance_rec obj4= new attdeance_rec(con,s1);
                break;

            case 5:
              update_record obj5=  new update_record(con, s1);
                break;

            case 6:
               delete_rec obj6= new delete_rec(con, s1);
                break;

            case 7:
                    menu obj7= new menu(con,s1);
                break;

            default:
                System.out.println("Invalid Choice ❌");
        }
    }
}