package org.application;


import entities.Employee;
import entities.outsourcedEmployee;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {


        Scanner sc  = new Scanner(System.in);
        Locale.setDefault(Locale.US);


        System.out.println("How many employees to register?:");
        int howMany = sc.nextInt();
        int i;
        sc.nextLine();
        List<Employee> employees = new ArrayList<>();

        for (i = 1; i <= howMany; i++) {
            System.out.println("WORKER #" + i);
            System.out.println("Outsourced Worker?:");
            String answer = sc.nextLine();
            System.out.println("Name of the employee: ");
            String name = sc.nextLine();
            System.out.println("Hours Worked: ");
            Integer hoursWorked = sc.nextInt();
            System.out.println("Hour Value: ");
            Double hourValue = sc.nextDouble();
            if(answer.equals("n")) {
                Employee commonWorker = new Employee(name, hoursWorked, hourValue);
                employees.add(commonWorker);
            } else {
                System.out.println("Additional charge for outsourced worker: ");
                Double additionalCharge = sc.nextDouble();
                Employee outsourcedWorker = new outsourcedEmployee(name, hoursWorked, hourValue, additionalCharge);
                employees.add(outsourcedWorker);

            }
            sc.nextLine();

        }
        System.out.println("DATA OF EMPLOYESS:");

        for (i = 0; i < howMany; i++) {

            System.out.println("WORKER #" + (i + 1));
            Employee y = employees.get(i);
            System.out.println(y.toString());


        }



    }


    }




