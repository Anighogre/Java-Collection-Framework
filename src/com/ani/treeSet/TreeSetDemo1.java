package com.ani.treeSet;

import java.util.TreeSet;

public class TreeSetDemo1 
{
	public static void main(String[] args) {
		TreeSet<Integer> set = new TreeSet<Integer>();
		set.add(78); // compareTo() of interface classs
		set.add(15);
		set.add(34);
		set.add(67);
		set.add(90);
//		set.add("NIT"); // java.lang.ClasscastException
//		set.add(null); // java.lang.NullPoniterException
		
		System.out.println(set);
	}
}
