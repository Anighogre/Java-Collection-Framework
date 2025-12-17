package com.ani.treeSet;

import java.util.TreeSet;

public class TreeSetDemo5 
{
	public static void main(String[] args) {
		TreeSet<StringBuffer> set = new TreeSet<StringBuffer>();
		set.add(new StringBuffer("B"));
		set.add(new StringBuffer("A"));
		set.add(new StringBuffer("C"));
		
		System.out.println(set);
		
		TreeSet<StringBuilder> set1 = new TreeSet<StringBuilder>();
		set1.add(new StringBuilder("B"));
		set1.add(new StringBuilder("A"));
		set1.add(new StringBuilder("C"));
		
		System.out.println(set1);
	}
}
