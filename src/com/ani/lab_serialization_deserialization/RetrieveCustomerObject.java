package com.ani.lab_serialization_deserialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class RetrieveCustomerObject 
{
	public void retriveObject(String path) throws IOException, ClassNotFoundException
	{
		
		FileInputStream fin = new FileInputStream(path);
		ObjectInputStream ois = new ObjectInputStream(fin);
		
		try(fin; ois;)
		{
			while(true)
			{
				Customer cust =(Customer)ois.readObject();
				System.out.println(cust);
			}
		} 
		catch(Exception e)
		{
			System.err.println("End of file has reached!!!");
		}
	}
}
