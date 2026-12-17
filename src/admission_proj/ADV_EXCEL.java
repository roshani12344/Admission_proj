package admission_proj;

import java.sql.Connection;
import java.util.Scanner;

public class ADV_EXCEL {

    Connection c;
    Scanner s1;
    int ch;

    public ADV_EXCEL(Connection c, Scanner s1) {
        this.c = c;
        this.s1 = s1;
        adv_detail();
    }

    public void adv_detail() {

        System.out.println("========= ADVANCE EXCEL COURSE =========");
        System.out.println("----------------------------------------");
        System.out.println("Course Name : Advance Excel Professional");
        System.out.println("Duration    : 3 Months");
        System.out.println("Fees        : 5000");
        System.out.println("Mode        : Offline / Online");
        System.out.println("Teacher     : Certified");
        System.out.println("----------------------------------------");

        System.out.println("Topics Covered:");
        System.out.println("1. Basic to Advanced Excel");
        System.out.println("2. Formulas & Functions");
        System.out.println("3. Pivot Table");
        System.out.println("4. VLOOKUP / HLOOKUP / XLOOKUP");
        System.out.println("5. Charts & Dashboard");
        System.out.println("6. Data Analysis Tools");

        System.out.println("----------------------------------------");
        System.out.println("Facilities:");
        System.out.println("- Lab Facility");
        System.out.println("- Study Material");
        System.out.println("- Certificate");
        System.out.println("- Interview Preparation");
        System.out.println("- Job Assistance");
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

            case 1:AdmissionFormPage obj1=
                new AdmissionFormPage(c, s1,"ADV EXCEL", "4000");
                break;

            case 2:Course_detil_Page obj2=
              new Course_detil_Page (c, s1);
                break;

            default:
                System.out.println("Invalid Choice");
                adv_detail();
        }
    }
}