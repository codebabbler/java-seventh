package org.com.miraj.OOP;

public class PayrollSystem {
    public static void main(String[] args) {

        // Create objects of subclasses
        FullTimeEmployee emp1 = new FullTimeEmployee(101, "John Doe", 50000);
        PartTimeEmployee emp2 = new PartTimeEmployee(102, "Jane Doe", 40, 1000);

        // Calculate salaries (Polymorphism in action)
        emp1.calculateSalary();
        emp2.calculateSalary();

        // Display employee details
        emp1.displayEmployeeDetails();
        emp2.displayEmployeeDetails();
    }
}
