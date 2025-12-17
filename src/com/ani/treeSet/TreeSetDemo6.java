package com.ani.treeSet;

import java.util.ArrayList;
import java.util.TreeSet;

public class TreeSetDemo6 
{
	public static void main(String[] args) {
		TreeSet<Character> set = new TreeSet<Character>();
		set.add('C');
		set.add('B');
		set.add('A');
		
		System.out.println(set);
		
		
		TreeSet<Character> set1 = new TreeSet<Character>(set);
		System.out.println(set1);
		
		System.out.println(".................................");
		
		ArrayList<String> listOfCity = new ArrayList<String>();
		
		listOfCity.add("hyderabad");
		listOfCity.add("hyderabad");
		listOfCity.add("pune");
		listOfCity.add("Mumbai");
		listOfCity.add("Ajmer");
		listOfCity.add("Surat");
		
		TreeSet<String> city = new TreeSet<String>(listOfCity);
		System.out.println(city);
	}
}
