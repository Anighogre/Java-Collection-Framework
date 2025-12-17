package com.ani.treeSet;

import java.util.TreeSet;

record Student(Integer id, String name)
{
	
}

public class TreeSetDemo4 
{
	public static void main(String[] args) {
		TreeSet<Student> set = new TreeSet<Student>((s1, s2)->s1.name().compareTo(s2.name()));
		set.add(new Student(333, "Scott"));
		set.add(new Student(111, "Zuber"));
		set.add(new Student(222, "Aryan"));
		
		set.forEach(System.out::println);
		
	}
}
