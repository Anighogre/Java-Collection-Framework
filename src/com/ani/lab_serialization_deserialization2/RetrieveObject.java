package com.ani.lab_serialization_deserialization2;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Scanner;


public class RetrieveObject 
{
	public static void main(String[] args) throws IOException {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter path ");
		String path = sc.nextLine();
		FileInputStream fin = new FileInputStream(path);
		ObjectInputStream ois = new ObjectInputStream(fin);
		
		try(fin; ois;)
		{
			while(true)
			{
				Student std =(Student)ois.readObject();
				System.out.println(std);
			}
		} 
		catch(Exception e)
		{
			System.err.println("End of file has reached!!!");
		}
		
	}
}
