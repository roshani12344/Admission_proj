package admission_proj;

import java.sql.Connection;
import java.util.Scanner;

public class JAVA {
    Connection c;
    Scanner s1;
    int ch;

    public JAVA(Connection c, Scanner s1) {
        this.c = c;
        this.s1 = s1;
        java_detail();
    }

    public void java_detail() {

        System.out.println("========= JAVA COURSE DETAIL =========");
        System.out.println("---------------------------------------");
        System.out.println("Course Name : JAVA Full Stack");
        System.out.println("Duration    : 6 Months");
        System.out.println("Fees        :  15000");
        System.out.println("Mode        : Offline / Online");
        System.out.println("Teacher     : Experienced Faculty");
        System.out.println("---------------------------------------");

        System.out.println("Topics Covered:");
        System.out.println("1. Core Java");
        System.out.println("2. OOPs Concept");
        System.out.println("3. Exception Handling");
        System.out.println("4. Collection Framework");
        System.out.println("5. JDBC");
        System.out.println("6. Mini Project");

        System.out.println("---------------------------------------");
        System.out.println("Facilities:");
        System.out.println("- Lab Facility");
        System.out.println("- Study Material");
        System.out.println("- Certificate");
        System.out.println("- Interview Preparation");  
        System.out.println("------ Batch Details ------");
        System.out.println("Batch: Morning Batch | Time: 9:00-11:00");
        System.out.println("Batch: Afternoon Batch | Time: 14:00-16:00");
        System.out.println("Batch: Evening Batch | Time: 17:00-19:00");
       System.out.println("---------------------------------------");
       System.out.println("1. Interested");
       System.out.println("2. Not Interested");
       System.out.println("Select your choice:");
       ch = s1.nextInt();

        switch (ch) {

            case 1: AdmissionFormPage obj1=
                new AdmissionFormPage(c, s1,"Java","10000");
                break;

            case 2:Course_detil_Page obj2=
              new Course_detil_Page (c, s1);
                break;

            default:
                System.out.println("Invalid Choice");
                java_detail();
        }
    }
}