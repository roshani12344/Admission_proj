package admission_proj;

import java.sql.Connection;
import java.util.Scanner;

public class menu {

    Connection con;
    Scanner s1;
    int ch;

    public menu(Connection con, Scanner s1) {

        this.con =con;
        this.s1 = s1;
         details();
    }
         public void details(){
             
         System.out.println("===MAGEMENT DETAILS==========");
        System.out.println("1... student record");
        System.out.println("2... office_details");
        System.out.println("3......logot");
        System.out.println("Select your choice");
          ch = s1.nextInt();

        switch (ch) {

            case 1:
                      student_record obj= new
                        student_record(con,s1);
                break;

            case 2:  
                     office_detail obj1= new office_detail(con,s1);
                break;
            case 3:
                      System.out.println("logout");
                      break;

            default:
                System.out.println("Invalid choice");
        }
    }
}
    
