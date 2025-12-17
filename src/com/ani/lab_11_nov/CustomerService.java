package com.ani.lab_11_nov;

import java.util.ArrayList;

public class CustomerService 
{
	private ArrayList<Customer> customers;
	
	public CustomerService()
	{
		this.customers = new ArrayList<Customer>();
	}
	
	
	public void addCustomer(Customer customer)
	{
		this.customers.add(customer);
	}
	
	private boolean isFirstCustomer(Customer customer)
	{
		for(Customer c : customers)
		{
			if(c.phone().equals(customer.phone()))
			{
				return false;
			}
		}
		return true;
	}
	
	public double calculateBill(Customer customer)
	{
		double bill = 0.0;
		if(isFirstCustomer(customer))
		{
			bill = 0.0;
		} else if(customer.distance()<=4)
		{
			bill =  80;
		} else if(customer.distance()>4)
		{
			bill =  80+((customer.distance()-4)*6);
		}
		
		return bill;
	}
	
	public void printBill(Customer cust)
	{
		System.out.println(cust.customerName()+" please pay your bill of RS."+calculateBill(cust));
	}
	
}
