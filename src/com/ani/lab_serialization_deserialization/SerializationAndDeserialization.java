package com.ani.lab_serialization_deserialization;

import java.io.IOException;
import java.util.Scanner;

public class SerializationAndDeserialization 
{
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter File Path :");
		String path = sc.nextLine();
		
		new StoreCustomerObject().storesObject(path);
		
		System.out.println("---------------------------------------");
		
		new RetrieveCustomerObject().retriveObject(path);
		
	}
}
