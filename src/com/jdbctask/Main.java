package com.jdbctask;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Service service = new ServiceImpl();

        while (true) {
            System.out.println("\n===== CRUD MENU =====");
            System.out.println("1.Create Database");
            System.out.println("2.Create Table");
            System.out.println("3.Insert");
            System.out.println("4.Update");
            System.out.println("5.Delete");
            System.out.println("6.Display");
            System.out.println("7.Exit");
            System.out.print("Enter Choice : ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Database Name : ");
                    String db = InputUtil.createDB(input);
                    service.createDatabase(db);
                    break;
                case 2:
                    service.createTable();
                    break;
                case 3:
                    Student student = new Student();
                    System.out.print("Register Number : ");
                    student.setRegNo(input.nextLine());
                    System.out.print("Name : ");
                    student.setName(input.nextLine());
                    System.out.print("Department : ");
                    student.setDept(input.nextLine());
                    System.out.print("Email : ");
                    student.setEmail(input.nextLine());
                    service.insertData(student);
                    break;
                case 4:
                    System.out.print("Register Number : ");
                    String reg = input.nextLine();
                    System.out.print("New Name : ");
                    String name = input.nextLine();
                    service.update(reg, name);
                    break;
                case 5:
                    System.out.print("Register Number : ");
                    String regNo = input.nextLine();
                    service.delete(regNo);
                case 6:
                    service.findAll();
                    break;
                case 7:
                    System.out.println("Thank You");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}