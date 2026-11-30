package com.oops.StudentPortal;
 abstract class EmployeeService implements EmployeePortal {

    Employee employee1;
    Employee employee2;
    Employee employee3;

    @Override
    public void addEmp(Employee emp) {

        if (employee1 == null) {
            employee1 = emp;
            System.out.println("Employee Added Successfully");
        }
        else if (employee2 == null) {
            employee2 = emp;
            System.out.println("Employee Added Successfully");
        }
        else if (employee3 == null) {
            employee3 = emp;
            System.out.println("Employee Added Successfully");
        }
        else {
            System.out.println("Employee Portal is Full");
        }
    }

    @Override
    public void deleteEmp(int empId) {

        if (employee1 != null && employee1.getEmpId() == empId) {
            employee1 = null;
            System.out.println("Employee Deleted Successfully");
        }
        else if (employee2 != null && employee2.getEmpId() == empId) {
            employee2 = null;
            System.out.println("Employee Deleted Successfully");
        }
        else if (employee3 != null && employee3.getEmpId() == empId) {
            employee3 = null;
            System.out.println("Employee Deleted Successfully");
        }
        else {
            System.out.println("Employee Not Found");
        }
    }

    @Override
    public void checkSal(int empId) {

        if (employee1 != null && employee1.getEmpId() == empId) {
            System.out.println(employee1.getEmpName() + " Salary: " + employee1.getSalary());
        }
        else if (employee2 != null && employee2.getEmpId() == empId) {
            System.out.println(employee2.getEmpName() + " Salary: " + employee2.getSalary());
        }
        else if (employee3 != null && employee3.getEmpId() == empId) {
            System.out.println(employee3.getEmpName() + " Salary: " + employee3.getSalary());
        }
        else {
            System.out.println("Employee Not Found");
        }
    }

    @Override
    public void grantPromotion(int empId) {

        if (employee1 != null && employee1.getEmpId() == empId) {
            employee1.setSalary(employee1.getSalary() + 5000);
            System.out.println("Promotion Granted");
            System.out.println("Updated Salary: " + employee1.getSalary());
        }
        else if (employee2 != null && employee2.getEmpId() == empId) {
            employee2.setSalary(employee2.getSalary() + 5000);
            System.out.println("Promotion Granted");
            System.out.println("Updated Salary: " + employee2.getSalary());
        }
        else if (employee3 != null && employee3.getEmpId() == empId) {
            employee3.setSalary(employee3.getSalary() + 5000);
            System.out.println("Promotion Granted");
            System.out.println("Updated Salary: " + employee3.getSalary());
        }
        else {
            System.out.println("Employee Not Found");
        }
    }
}