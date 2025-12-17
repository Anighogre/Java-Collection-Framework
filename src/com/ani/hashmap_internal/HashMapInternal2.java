package com.ani.hashmap_internal;

import java.util.HashMap;
import java.util.Objects;

class Customer
{
	private Integer id;
	private String name;
	
	public Customer(Integer id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	@Override
	public int hashCode()
	{
		return Objects.hash(id, name);
	}

	
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + "]";
	}	
}

public class HashMapInternal2 
{
	public static void main(String[] args) {
		Customer c1 = new Customer(111, "Scott");
		Customer c2 = new Customer(111, "Scott");
		
		System.out.println(c1.hashCode()+" : "+c2.hashCode());
		System.out.println(c1.equals(c2));
		
		System.out.println(".................................");
		
		HashMap<Customer, String> map = new HashMap<Customer, String>();
		
		map.put(c1, "A");
		map.put(c2, "B");
		
		
		System.out.println(map.size());
		System.out.println(map);
				
		
	}
}
