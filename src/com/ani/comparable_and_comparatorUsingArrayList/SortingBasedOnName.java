package com.ani.comparable_and_comparatorUsingArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortingBasedOnName
{
	public static void main(String[] args) {
		List<Product> list = new ArrayList<Product>();
		
		list.add(new Product(111, "Anirudh", 24000));
		list.add(new Product(444, "Vaibhav", 49000));
		list.add(new Product(333, "Vithoba", 90000));
		list.add(new Product(555, "Shreyas", 76000));
		list.add(new Product(222, "Omkar", 87000));
		
		Collections.sort(list);
		
		list.forEach(System.out::println);
	
	}
}
