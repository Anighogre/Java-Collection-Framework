package com.ani.priority_queue;

import java.util.PriorityQueue;

record Task(String name, Integer priority)
{
	
}

public class PriorityQueueDemo4 
{
	public static void main(String[] args) {
		
		PriorityQueue<Task> p = new PriorityQueue<Task>((t1, t2) -> t1.priority().compareTo(t2.priority()));
		p.add(new Task("Submit report", 4));
		p.add(new Task("Find Bug", 2));
		p.add(new Task("Write program", 1));
		p.add(new Task("Execute Program", 3));
		
		while(!p.isEmpty())
		{
			System.out.println("Executing :"+p.poll());
		}
	}
}
