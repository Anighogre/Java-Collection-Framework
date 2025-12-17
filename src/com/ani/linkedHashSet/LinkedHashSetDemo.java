package com.ani.linkedHashSet;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo
{
	public static void main(String[] args) {
		LinkedHashSet<String> lhs = new LinkedHashSet<String>();
		
		lhs.add("Ravi");
		lhs.add("Vijay");
		lhs.add("Ravi");
		lhs.add("Ajay");
		lhs.add("pavan");
		lhs.add("shiva");
		lhs.add(null);
		lhs.add("ganesh");
		lhs.forEach(str -> System.out.println(str));
	}
}
