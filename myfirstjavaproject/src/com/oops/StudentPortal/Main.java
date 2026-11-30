
package com.oops.StudentPortal;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ServiceImp service = new ServiceImp();

        for (int i = 1; i <= 3; i++) {

            System.out.println("Enter Employee ID:");
            int id = sc.nextInt();

            System.out.println("Enter Employee Name:");
            String name = sc.next();

            System.out.println("Enter Employee Salary:");
            double salary = sc.nextDouble();

            Employee emp = new Employee(id, name, salary);

            service.addEmp(emp);
        }

        System.out.println("\nEnter Employee ID to Check Salary:");
        service.checkSal(sc.nextInt());

        System.out.println("\nEnter Employee ID for Promotion:");
        service.grantPromotion(sc.nextInt());

        System.out.println("\nEnter Employee ID to Delete:");
        service.deleteEmp(sc.nextInt());

        sc.close();
    }
}