package admission_proj;

import java.sql.Connection;
import java.util.Scanner;

public class PythonPage {
 

   

    Connection c;
    Scanner s1;
    int ch;

    public PythonPage(Connection c, Scanner s1) {
        this.c = c;
        this.s1 = s1;
        python_detail();
    }

    public void python_detail() {

        System.out.println("========= PYTHON COURSE DETAIL =========");
        System.out.println("----------------------------------------");
        System.out.println("Course Name : Python Full Stack");
        System.out.println("Duration    : 5 Months");
        System.out.println("Fees        : 7000");
        System.out.println("class        : Offline / Online");
        System.out.println("Teacher     : Industry Expert");
        System.out.println("----------------------------------------");

        System.out.println("Topics Covered:");
        System.out.println("1. Python Basics");
        System.out.println("2. OOP in Python");
        System.out.println("3. File Handling");
        System.out.println("4. MySQL with Python");
        System.out.println("5. Django Basics");
        System.out.println("6. Mini Project");

        System.out.println("----------------------------------------");
        System.out.println("Facilities:");
        System.out.println("- Lab Facility");
        System.out.println("- Study Material");
        System.out.println("- Certificate");
        System.out.println("- Interview Preparation");
        System.out.println("- Placement Assistance");
          System.out.println("------ Batch Details ------");
        System.out.println("Batch: Morning Batch | Time: 9:00-11:00");
        System.out.println("Batch: Afternoon Batch | Time: 14:00-16:00");
        System.out.println("Batch: Evening Batch | Time: 17:00-19:00");

        System.out.println("----------------------------------------");
        System.out.println("1. Interested");
        System.out.println("2. Not Interested");
        System.out.println("Select your choice:");

        ch = s1.nextInt();

        switch (ch) {

            case 1:AdmissionFormPage obj3=
                new AdmissionFormPage(c, s1,"Python","15000");
                break;

            case 2:Course_detil_Page obj2=
              new Course_detil_Page (c, s1);
                break;

            default:
                System.out.println("Invalid Choice");
                python_detail();
        }
    }
}