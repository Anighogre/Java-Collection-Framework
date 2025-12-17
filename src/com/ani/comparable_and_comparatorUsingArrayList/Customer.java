package com.ani.comparable_and_comparatorUsingArrayList;

public class Customer 
{
	private Integer customerNumber;
	private String customerName;
	private double customerBill;
	
	
	public Customer(int customerNumber, String customerName, double customerBill) {
		super();
		this.customerNumber = customerNumber;
		this.customerName = customerName;
		this.customerBill = customerBill;
	}
	
	public Integer getCustomerNumber() {
		return customerNumber;
	}
	
	public String getCustomerName() {
		return customerName;
	}

	public double getCustomerBill() {
		return customerBill;
	}

	@Override
	public String toString() {
		return "Customer [customerNumber=" + customerNumber + ", customerName=" + customerName + ", customerBill="
				+ customerBill + "]";
	}
	
	
	
}
