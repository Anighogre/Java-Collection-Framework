package com.ani.lab_11_nov;

public record Customer(Integer 	custId, String customerName, String pickupLocation, String dropLocation, Integer distance, String phone) 
{
	public Customer
	{
		
			if(custId<0)
			{
				try
				{
					throw new IllegalArgumentException(" Customer ID must be positive.");
				}
				catch(IllegalArgumentException e)
				{
					System.err.println(e.getMessage());
				}
			}
			
			if(customerName == null || customerName.trim().isEmpty() || customerName.equals("null"))
			{
				try
				{
						throw new IllegalArgumentException("Customer name cannot be null or blank.");	
				} 
				catch(IllegalArgumentException e) 
				{
					System.err.println(e.getMessage());
				}
			}
			
			if(pickupLocation == null || pickupLocation.trim().isEmpty() || pickupLocation.equals("null"))
			{
				try
				{
					throw new IllegalArgumentException("Pickup location cannot be null or blank.");
				}
				catch(IllegalArgumentException e)
				{
					System.err.println(e.getMessage());
				}
			}
			
			if(dropLocation == null || dropLocation.trim().isEmpty() || dropLocation.equals("null"))
			{
				try
				{
					throw new IllegalArgumentException("Drop location cannot be null or blank.");
				}
				catch(IllegalArgumentException e)
				{
					System.err.println(e.getMessage());
				}
			}
			
			if(distance<=0)
			{
				try
				{
					throw new IllegalArgumentException("Distance cannot be negative.");
				}
				catch(IllegalArgumentException e)
				{
					System.err.println(e.getMessage());
				}
			}
			
			
			if(phone.matches("\\d{10}"))
			{
			} else {
				try
				{
					throw new IllegalArgumentException("Phone number must be 10 digits only.");
				}
				catch(IllegalArgumentException e)
				{
					System.err.println(e.getMessage());
				}
			}
			
			
		
	}
}
