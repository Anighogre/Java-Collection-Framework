package com.ani.priority_queue;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo3 
{
	public static void main(String[] args) {
		
		Queue<Integer> q = new PriorityQueue<Integer>(Comparator.reverseOrder());
		q.add(15);
		q.add(5);
		q.add(25);
		q.add(10);
		
		System.out.println(q);
	}
}
