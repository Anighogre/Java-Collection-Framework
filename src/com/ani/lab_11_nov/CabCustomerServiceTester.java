package com.ani.lab_11_nov;

import java.util.Scanner;

public class CabCustomerServiceTester 
{
	public static void main(String[] args) {
		
		CustomerService service = new CustomerService();
		
		service.addCustomer(new Customer(222, "Akshay", "Begumppet", "HI-Tech", 8, "5676542384"));
		service.addCustomer(new Customer(333, "Omkar", "Ameerpet", "KBHP", 12, "9876543456"));
		service.addCustomer(new Customer(191, "Anirudh", "Ameerpet", "Begumpet", 5, "8498699631"));
		service.addCustomer(new Customer(333, "Omkar", "HI-Tech", "KBHP", 9, "8790876578"));
		service.addCustomer(new Customer(333, "Omkar", "Begumpet", "KBHP", 9, "8790876578"));
		service.addCustomer(new Customer(111, "Anirudh", "Ameerpet", "HI-Tech", 6, "7498648631"));
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Customer id:");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.println("enter Customer name");
		String name = sc.nextLine();
		
		System.out.println("Enter Source ");
		String source = sc.nextLine();
		
		System.out.println("Enter destination");
		String destination = sc.nextLine();
		
		System.out.println("Enter Distance ");
		int distance = Integer.parseInt(sc.nextLine());
		
		System.out.println("enter Customer Phone no");
		String phone = sc.nextLine();
		
		Customer cust = new Customer(id, name, source, destination, distance, phone);
		service.printBill(cust);
	}
}
