package com.ani.lab_serialization_deserialization2;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class StoreObject 
{
	@SuppressWarnings("resource")
	public static void main(String[] args) throws IOException {
		
		ArrayList<Student> al = new ArrayList<Student>();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter How many Object you want to store :");
		int noOfObj = Integer.parseInt(sc.nextLine());
		
		for(int i=1; i<=noOfObj; i++)
		{
			al.add(Student.getStudentObject());
		}
		
		System.out.println("Enter Path where you want to store :");
		String path = sc.nextLine();
		
		FileOutputStream fout = new FileOutputStream(path);
		ObjectOutputStream oot = new ObjectOutputStream(fout);
		
		try(fout; oot;)
		{
			for(int i=0; i<al.size(); i++)
			{
				Iterator<Student> it = al.iterator();
				while(it.hasNext())
				{
					oot.writeObject(it.next());
				}
			}
			System.out.println("Object Stores Successfully!!");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
}
