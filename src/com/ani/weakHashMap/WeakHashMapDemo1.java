package com.ani.weakHashMap;

import java.util.WeakHashMap;

record Product(Integer id, String name, Double price)
{
	@Override
	public void finalize()
	{
		System.out.println("Product obj is eligible for gc");
	}
}

public class WeakHashMapDemo1 
{
	public static void main(String[] args) {
		Product p1 = new Product(111, "Laptop", 96000D);
//		HashMap<Product, String> map = new HashMap<Product, String>();
		WeakHashMap<Product, String> map = new WeakHashMap<Product, String>();
		
		map.put(p1, "Hyd");
		System.out.println(map);
		
		p1 = null;
		System.gc();
		
		try
		{
			Thread.sleep(5000);
		}
		catch(InterruptedException e)
		{
		}
		
		System.out.println(map);
		
	}
}
