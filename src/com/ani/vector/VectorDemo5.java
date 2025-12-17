package com.ani.vector;

import java.util.Iterator;
import java.util.Vector;

class Concurrent extends Thread
{
	private Vector<String> listOfFruit;
	
	public Concurrent(Vector<String> listOfFruit)
	{
		super();
		this.listOfFruit = listOfFruit;
	}
	
	public void run()
	{
		try
		{
			Thread.sleep(2000);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		listOfFruit.add("pear");
	}
}

public class VectorDemo5 
{
	public static void main(String[] args) throws InterruptedException {
		Vector<String> fruits = new Vector<String>();
		
		fruits.add("orange");
		fruits.add("Mango");
		fruits.add("Pomogranate");
		fruits.add("Apple");
		fruits.add("Papaya");
		fruits.add("pear");
		
		Concurrent con = new Concurrent(fruits);
		
		con.start();
		
		Iterator<String> iterator = fruits.iterator();
		
		while(iterator.hasNext())
		{
			System.out.println(iterator.next());
			Thread.sleep(500);
		}
	}
}
