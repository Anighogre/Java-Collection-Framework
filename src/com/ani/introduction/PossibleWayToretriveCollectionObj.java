package com.ani.introduction;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.Vector;

public class PossibleWayToretriveCollectionObj 
{
	public static void main(String[] args) {
		
		Vector<String> listOfCity = new Vector<String>();
		
		listOfCity.add("Hyderabad");
		listOfCity.add("Kolkatta");
		listOfCity.add("Pune");
		listOfCity.add("Indore");
		listOfCity.add("Mumbai");
		
		System.out.println("1. By using toString() method :");
		System.out.println(listOfCity);
		
		System.out.println("2. by using ordinary for loop :");
		for(int i=0; i<listOfCity.size(); i++)
		{
			System.out.println(listOfCity.get(i));
		}
		
		System.out.println("3. By using for Each loop :");
		for(String city : listOfCity)
		{
			System.out.println(city);
		}
		
		System.out.println("4. By using Enumaration Interface :");
		Enumeration<String> elements = listOfCity.elements();
		
		while(elements.hasMoreElements())
		{
			System.out.println(elements.nextElement());
		}
		
		System.out.println("5. By using Iterator interface :");
		Iterator<String> itr = listOfCity.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		System.out.println("6. By using ListIterator interface :");
		
		ListIterator<String> listItr = listOfCity.listIterator();
		
		System.out.println("IN FORWARD DIRECTION");
		
		while(listItr.hasNext())
		{
			System.out.println(listItr.next());
		}
		
		System.out.println("IN BACKWARD DIRECTION");
		while(listItr.hasPrevious())
		{
			System.out.println(listItr.previous());
		}
		
		System.out.println("7. By using splitIterator interface :");
		Spliterator<String> spliterator = listOfCity.spliterator();
		
		spliterator.forEachRemaining(city -> System.out.println(city));
		
		System.out.println("8. By using forEach method :");
		listOfCity.forEach(city -> System.out.println(city.toUpperCase()));
		
		System.out.println("9. By uding Method reference :");
		listOfCity.forEach(System.out::println);
		
		System.out.println("10. By using Stream() method of collection interface :");
		listOfCity.stream().forEach(System.out::println);
		
	
		System.out.println("11. By using parallelStream() method of collection interface :");
		listOfCity.parallelStream().forEach(System.out::println);
		
		
		
	}
}
