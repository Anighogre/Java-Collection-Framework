package com.ani.Course_Registration_Sys_using_HashMap;

import java.util.HashMap;

record Employee(Integer id, String empName)
{
	
}

public class HashMapDemo4
{
	public static void main(String[] args) {
		
		Employee e1 = new Employee(101, "Aryan");
		Employee e2 = new Employee(102, "Pooja");
		Employee e3 = new Employee(101, "Aryan");
		Employee e4 = e2;
		
		HashMap<Employee, String> map = new HashMap<Employee, String>();
		
		map.put(e1, "Ameerpet");
		map.put(e2, "S.R Nagar");
		map.put(e3, "Begumpet");
		map.put(e4, "Pankagutta");
		
		map.forEach((k, v)-> System.out.println(k + " : " + v ));
	}
}
