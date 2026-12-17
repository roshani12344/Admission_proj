package admission_proj;

import java.sql.Connection;
import java.util.Scanner;

public class Course_detil_Page {

    int ch;
    Connection c;
    Scanner s1;

    public Course_detil_Page(Connection c, Scanner s1) {

        this.c = c;
        this.s1 = s1;
        show_course_menu();
    }

    public void show_course_menu() {

        System.out.println("1..... PYTHON");
        System.out.println("2..... JAVA");
        System.out.println("3..... ADV_EXCEL");
        System.out.println("4..... GO TO Login page");
        System.out.println("Select your choice");

        ch = s1.nextInt();

        switch (ch) {

            case 1: PythonPage obj4=
                new PythonPage(c, s1);
                break;

            case 2:JAVA obj3=
                new JAVA(c, s1);
                break;

            case 3:ADV_EXCEL obj2=
                new ADV_EXCEL(c, s1);
                break;

            case 4:loginpage obj1=
                new loginpage(c, s1);
                break;

            default:
                System.out.println("Invalid choice");
                show_course_menu();
        }
    }
}