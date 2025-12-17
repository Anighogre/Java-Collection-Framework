package com.ani.introduction;

import java.util.Vector;

public class ForEachMethodInternalDemo3
{
	public static void main(String[] args) 
	{
		Vector<String> listOfCity = new Vector<String>();
		
		listOfCity.add("Hyderabad");
		listOfCity.add("Kolkatta");
		listOfCity.add("Pune");
		listOfCity.add("Indore");
		listOfCity.add("Mumbai");
		
		listOfCity.forEach(city->System.out.println(city));
	}
}
