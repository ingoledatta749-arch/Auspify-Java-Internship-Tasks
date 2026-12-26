package com.payroll;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeePayrollSystem {

    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== Employee Payroll System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Calculate Salary");
            System.out.println("3. Generate Payslip");
            System.out.println("4. Display Employee Records");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Invalid input! Enter a number.");
                sc.nextLine();
                choice = 0;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Basic Salary: ");
                    double salary = sc.nextDouble();

                    if (salary <= 0) {
                        System.out.println("Invalid salary!");
                        break;
                    }

                    employees.add(new Employee(id, name, salary));
                    System.out.println("Employee added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int calculateId = sc.nextInt();

                    boolean calculateFound = false;

                    for (Employee e : employees) {
                        if (e.employeeId == calculateId) {

                            double tax = e.basicSalary * 0.10;
                            double deduction = e.basicSalary * 0.05;
                            double netSalary = e.basicSalary - tax - deduction;

                            System.out.println("Basic Salary: " + e.basicSalary);
                            System.out.println("Tax: " + tax);
                            System.out.println("Deduction: " + deduction);
                            System.out.println("Net Salary: " + netSalary);

                            calculateFound = true;
                            break;
                        }
                    }

                    if (!calculateFound) {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int payslipId = sc.nextInt();

                    boolean payslipFound = false;

                    for (Employee e : employees) {
                        if (e.employeeId == payslipId) {

                            double tax = e.basicSalary * 0.10;
                            double deduction = e.basicSalary * 0.05;
                            double netSalary = e.basicSalary - tax - deduction;

                            System.out.println("\n===== Employee Payslip =====");
                            System.out.println("Employee ID: " + e.employeeId);
                            System.out.println("Employee Name: " + e.employeeName);
                            System.out.println("Basic Salary: " + e.basicSalary);
                            System.out.println("Tax: " + tax);
                            System.out.println("Deduction: " + deduction);
                            System.out.println("Net Salary: " + netSalary);

                            payslipFound = true;
                            break;
                        }
                    }

                    if (!payslipFound) {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 4:
                    if (employees.isEmpty()) {
                        System.out.println("No employee records found.");
                    } else {
                        for (Employee e : employees) {
                            System.out.println("Employee ID: " + e.employeeId);
                            System.out.println("Name: " + e.employeeName);
                            System.out.println("Basic Salary: " + e.basicSalary);
                            System.out.println("-------------------------");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Employee Payroll System.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}