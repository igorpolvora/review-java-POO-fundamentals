package ProblemaEmployee.application;

import java.util.Locale;
import java.util.Scanner;

import ProblemaEmployee.entities.Employee;

public class Program {

    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Employee employee = new Employee();

        System.out.print("Name: ");
        employee.name = sc.next();
        System.out.print("Gross salary: ");
        employee.grossSalary = sc.nextDouble();
        System.out.print("Tax: ");
        employee.tax = sc.nextDouble();
        System.out.println();

        System.out.printf("Employee: %s, $ %.2f%n", employee.netSalary());

        System.out.println("Which percentage to increase salary? ");
        double percentage = sc.nextDouble();
        
        employee.increaseSalary(percentage);

        System.out.printf("Employee: %s, $ %.2f%n", employee.name, employee.netSalary());
        sc.close();
    }
    
}
