package com.ani.treeMap;

import java.util.TreeMap;

record Student(Integer id, String name) implements Comparable<Student>
{
	@Override
	public int compareTo(Student s2)
	{
		return this.name().compareTo(s2.name());
	}
}

public class TreeMapDemo4 {
	public static void main(String[] args) {
		TreeMap<Student, String> map = new TreeMap<Student, String>();
		map.put(new Student(333, "Anirudh"), "Hyd");
		map.put(new Student(111, "Vaibhav"), "Latur");
		map.put(new Student(444, "Akshay"), "Pune");
		map.put(new Student(222, "Omkar"), "Nagpur");
		
		map.forEach((k, v)-> System.out.println(k+" -> "+v));
	}
}
