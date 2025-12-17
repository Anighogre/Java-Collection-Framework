package com.ani.introduction;

import java.util.ArrayList;
import java.util.Vector;

public class PerformanceOfListAndVector 
{
	public static void main(String[] args) {
		Vector v1 = new Vector();
		
		long StartTime = System.currentTimeMillis();
		
		
		for(int i = 0; i<= 99999; i++)
		{
			v1.add(i);
		}
		
		long endtime = System.currentTimeMillis();
		System.out.println("time taken by vector is "+(endtime-StartTime+" ms"));
		
		System.out.println("-------------------------------------------------");
		
		ArrayList list = new ArrayList();
		StartTime = System.currentTimeMillis();
		
		for(int i = 0; i<=99999; i++)
		{
			list.add(i);
		}
		
		endtime = System.currentTimeMillis();
		
		System.out.println("time taken by ArrayList is "+(endtime-StartTime)+" ms");
		
	}
}
