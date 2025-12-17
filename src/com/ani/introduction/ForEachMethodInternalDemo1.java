package com.ani.introduction;

import java.util.Vector;
import java.util.function.Consumer;

public class ForEachMethodInternalDemo1 
{
	public static void main(String[] args) {
		Vector<String> listOfCitiy = new Vector<String>();
		
		listOfCitiy.add("Hyderabad");
		listOfCitiy.add("Kolkatta");
		listOfCitiy.add("Pune");
		listOfCitiy.add("Indore");
		listOfCitiy.add("Mumbai");

		Consumer<String> cons = new Consumer<String>() {
			
			@Override
			public void accept(String city) {
				System.out.println(city);
			}
		};
		
		listOfCitiy.forEach(cons);
	}
}
