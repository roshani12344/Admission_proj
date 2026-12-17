package admission_proj;

import java.sql.Connection;
import java.util.Scanner;

public class office_detail {

    Connection con;
    Scanner s1;

    public office_detail(Connection c, Scanner s1) {
        this.con = c;
        this.s1 = s1;
        menu(con, s1);
    }

    public void menu(Connection con1, Scanner s11) {

        System.out.println("--------- OFFICE PAGE ---------");
        System.out.println("1... Staff Details");
        System.out.println("2... Teacher Details");
        System.out.println("3... go to menu page");
        System.out.print("Enter your choice: ");

        int ch = s1.nextInt();
        s1.nextLine();

        switch (ch) {

            case 1:
                StaffDetails obj1 = new StaffDetails(con, s1);
                break;


            case 2:
                    TeacherDetails obj = new   TeacherDetails (con,s1);
                break;

            case 3:
                     menu obj2= new menu(con,s1);

            default:
                System.out.println("Invalid Choice");
        }
           menu(con,s1);
         

    }

}