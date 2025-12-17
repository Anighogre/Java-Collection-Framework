package com.ani.comparable_and_comparatorUsingArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortingWithComparator
{
	public static void main(String[] args) {
		List<Customer> list = new ArrayList<Customer>();
		
		list.add(new Customer(111, "Anirudh", 24000));
		list.add(new Customer(444, "Vaibhav", 49000));
		list.add(new Customer(333, "Vithoba", 90000));
		list.add(new Customer(555, "Shreyas", 76000));
		list.add(new Customer(222, "Omkar", 87000));
		
		
		
		list.sort(Comparator.comparing(Customer::getCustomerBill));
		list.forEach(System.out::println);
		
		System.out.println("\n........................................\n");
		
		
		// sorting Based on customer number
		
		System.out.println("sorting Based on customer number");
		Collections.sort(list, (c1, c2)->c1.getCustomerNumber().compareTo(c2.getCustomerNumber()));
		list.forEach(System.out::println);
		
		// Sorting Based on customer name
		System.out.println("Sorting Based on customer name");
		Collections.sort(list, (c1, c2)-> c1.getCustomerName().compareTo(c2.getCustomerName()));
		list.forEach(System.out::println);
		
		
		// Sorting Based on customer bill
			Comparator<Customer> cust = new Comparator<Customer>() {
			@Override
			public int compare(Customer c1, Customer c2) {
				
				return Double.compare(c1.getCustomerBill(), c2.getCustomerBill());
			}
		};
		
		Collections.sort(list, cust);
		System.out.println("Sorting Based on customer Bill");
		list.forEach(System.out::println);
	}
}
