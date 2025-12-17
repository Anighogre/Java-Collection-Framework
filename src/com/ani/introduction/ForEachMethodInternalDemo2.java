package com.ani.introduction;

import java.util.Vector;
import java.util.function.Consumer;

public class ForEachMethodInternalDemo2
{
	public static void main(String[] args) {
		Vector<String> listOfCity = new Vector<String>();
		
		listOfCity.add("Hyderabad");
		listOfCity.add("Kolkatta");
		listOfCity.add("Pune");
		listOfCity.add("Indore");
		listOfCity.add("Mumbai");
		
		Consumer<String> cons = city -> System.out.println(city);
		
		listOfCity.forEach(cons);
	}
}
