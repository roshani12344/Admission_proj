package admission_proj;

import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class loginpage {

    Connection con;
    PreparedStatement st;
    ResultSet rs;
    Scanner s1;
    String user, pass;
    int ch;

  public loginpage(Connection con, Scanner s1) {
    this.s1 = s1;
    getConnection();   
    menuChoice();    
}

    public void getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/stud",
                    "root",
                    "priya"
            );

        } catch (Exception e) {
            System.out.println("Error = " + e);
        }
    }

   
    public void menuChoice() {
        System.out.println("------------------------------------");
        System.out.println("---------- LOGIN PAGE --------------");
        System.out.println("------------------------------------");
        System.out.println("1. Login");
        System.out.println("2. corouse details");
        System.out.println("3. Exit");
        System.out.println("Enter your choice:");

        ch = s1.nextInt();

        validate();
    }

    public void validate() {

        switch (ch) {

            case 1:
                System.out.println("Enter username:");
                user = s1.next();

                System.out.println("Enter password:");
                pass = s1.next();

                try {

                    st = con.prepareStatement(
                            "SELECT * FROM cons WHERE user=? AND pass=?"
                    );

                    st.setString(1, user);
                    st.setString(2, pass);

                    rs = st.executeQuery();

                    if (rs.next()) {
                        System.out.println("Login Successfully");
                        menu obj = new menu(con, s1);
                    } else {
                        System.out.println("Login Incorrect ");
                        menuChoice();  
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case 2:
                new Course_detil_Page(con, s1);
             
                break;

            case 3:
                System.out.println("Thank You!");
                System.exit(0);
                break;

            default:
                System.out.println("Invalid Choice");
                menuChoice();
        }
    }
}