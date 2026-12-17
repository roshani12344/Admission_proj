/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admission_proj;

import java.sql.Connection;
import java.util.Scanner;

/**
 *
 * @author PriyaShukla
 */
public class test_page {
    public static void main(String[] args) {   

        Scanner s1 = new Scanner(System.in);
        Connection con = null;
        loginpage obj = new loginpage(con, s1);

    }
}