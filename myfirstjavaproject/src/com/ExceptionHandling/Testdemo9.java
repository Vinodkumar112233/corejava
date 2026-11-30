package com.ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

public class Testdemo9 {

    public static void main(String[] args) {

        // 1. FileNotFoundException
        try {
            FileInputStream fis = new FileInputStream("C:\\Users\\vinod\\Desktop\\abc.txt");
        } catch (FileNotFoundException e) {
            System.out.println("FileNotFoundException: " + e);
        }

        // 2. IOException
        try {
            throw new IOException("IO Exception Occurred");
        } catch (IOException e) {
            System.out.println("IOException: " + e);
        }

        // 3. ClassNotFoundException
        try {
            Class.forName("com.demo.xyz");
        } catch (ClassNotFoundException e) {
            System.out.println("ClassNotFoundException: " + e);
        }

        // 4. InterruptedException
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("InterruptedException: " + e);
        }

        // 5. SQLException
        try {
            throw new SQLException("SQL Exception Occurred");
        } catch (SQLException e) {
            System.out.println("SQLException: " + e);
        }

        System.out.println("Program Completed");

    }
}