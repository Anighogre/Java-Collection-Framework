package com.ani.lab_serialization_deserialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class StoreCustomerObject 
{
	@SuppressWarnings("resource")
	public void storesObject( String path) throws IOException
	{
		Scanner sc = new Scanner(System.in);
		
		FileOutputStream fout = new FileOutputStream(path);
		ObjectOutputStream oos = new ObjectOutputStream(fout);
		
		try(fout; oos;)
		{
			System.out.println("How many Employee Object :");
			int noOfObje = Integer.parseInt(sc.nextLine());
			
			for(int i=1; i<=noOfObje; i++)
			{
				Customer cust = Customer.getCustomerObject();
				oos.writeObject(cust);
			}
			System.out.println("Object Stores Successfully!!");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
