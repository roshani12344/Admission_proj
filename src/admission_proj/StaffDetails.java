package admission_proj;

import java.sql.Connection;
import java.util.Scanner;

public class StaffDetails {

    Connection con;
    Scanner s1;
    int ch;

    StaffDetails(Connection con, Scanner s1) {
        this.con = con;
        this.s1 = s1;
        staffMenu();
    }

    public void staffMenu() {

        System.out.println("\n===== STAFF MANAGEMENT =====");
        System.out.println("1. Add Staff");
        System.out.println("2. View Staff");
        System.out.println("3. Update Staff");
        System.out.println("4. Delete Staff");
        System.out.println("5. Search Staff");
        System.out.println("6. Staff salary record");
        System.out.println("7..staff Attdeance");
        System.out.println("8. Back to Office Page");
        System.out.print("Enter Your Choice: ");

        ch = s1.nextInt();

        switch (ch) {

            case 1:
                AddStaff obj= new AddStaff(con, s1);
                break;

            case 2:
               ViewStaff obj2 = new ViewStaff(con, s1);
                break;

            case 3:
               UpdateStaff obj3= new UpdateStaff(con, s1);
                break;

            case 4:
              DeleteStaff obj4=  new DeleteStaff(con, s1);
                break;

            case 5:
                SearchStaff obj5=new SearchStaff(con, s1);
                break;
            case 6:
                   staff_salary_record obj6= new staff_salary_record(con,s1);
                   break;
                    
            case 7:
               StaffAttendance obj7= new StaffAttendance(con, s1);
                break;

            case 8:
               office_detail obj1= new office_detail(con, s1);
                break;

            default:
                System.out.println("Invalid Choice ❌");
        }
    }
}