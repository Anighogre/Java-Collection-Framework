package com.ani.treeSet;

import java.util.TreeSet;

record Employee(Integer id, String name) implements Comparable<Employee>
{

	@Override
	public int compareTo(Employee e2) {
		return this.id().compareTo(e2.id());
	}
	
}

public class TreeSetDemo3 
{
	public static void main(String[] args) {
		TreeSet<Employee> set = new TreeSet<Employee>();
		set.add(new Employee(333, "Scott"));
		set.add(new Employee(111, "Zuber"));
		set.add(new Employee(222, "Aryan"));
		
		set.forEach(System.out::println);
	}
}
