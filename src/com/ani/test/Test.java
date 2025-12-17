package com.ani.test;

import java.util.TreeSet;

public class Test
{
	public static void main(String[] args) {
		
		TreeSet tree = new TreeSet();
		tree.add("nit");
		tree.add("Technology");
		tree.add("Naresh");
		System.out.println(tree.descendingSet());
	
//		Map<String,String> map = new HashMap<>();
//		map.put("Ravi","Ampt");
//		map.put(new String("Ravi"),"Hyd");
//
//		System.out.println(map);
//
//		Integer i1 = 128;
//		Integer i2 = 128;		
//		System.out.println(i1==i2);
//		System.out.println(i1.equals(i2));
		
//		Map<Integer,String> map = new HashMap<>();
//		map.put(128,"Ampt");
//		map.put(new Integer(128),"Hyd");
//		System.out.println(map.size());

		
//		HashMap hash = new HashMap<>();
//		hash.put("nit", 500);
//		hash.put("info", 644);
//		hash.put("tech", "google");
//		System.out.println(hash.get("tech"));
//		System.out.println(hash.get("google"));
//		System.out.println(hash.getOrDefault("nit", "Technology"));
//		System.out.println(hash.get("info"));
		
//		HashMap hash = new HashMap<>();
//		hash.put("nit", 500);
//		hash.put("info", 644);
//		hash.put("tech", "google");
//		System.out.println(hash.get("tech"));
//		System.out.println(hash.get("google"));
//		System.out.println(hash.getOrDefault("nit", "Technology"));
//		System.out.println(hash.get("info"));
		
//		Map<String, Integer> map = new HashMap<>();
//		map.put("apple", 1);
//		map.put("banana", 2);
//		map.put("orange", 3);
//
//		map.replaceAll((k, v) -> v * 2);
//
//		System.out.println(map);

//		HashMap participant = new HashMap();
//        participant.put(1 + 1, "Dhoni");
//        participant.put(1 + 1, "Kohli");
//        participant.put(2 + 1, "Rohit");
//        Set set = participant.entrySet();
//        Iterator itr = set.iterator();
//        while (itr.hasNext()) {
//            Map.Entry m = (Entry) itr.next();
//            System.out.print(m.getKey() + " " + m.getValue()+" ");
//        } 
		
//		 Map<ToDos, String> m = new HashMap<ToDos, String>();
//         ToDos t1 = new ToDos("Monday");
//         ToDos t2 = new ToDos("Monday");
//         ToDos t3 = new ToDos("Tuesday");
//         m.put(t1, "doLaundry");
//         m.put(t2, "payBills");
//         m.put(t3, "cleanAttic");
//         System.out.println(m.size());

//		
//        NavigableMap<Integer, String> map = new TreeMap<Integer, String>();
//        map.firstKey();
//        System.out.println(map.size());
		
//	     Map<String, Integer> map = new HashMap<String, Integer>();
//         map.put("T", 1);
//         map.put("M", 2);
//         map.keySet().add("A",3);
//         System.out.println(map.size());
		
//		  Map<String, String> map = new HashMap<>();
//	        map.put(null, "A");
//	        map.put("One", "B");
//	        map.put(null, "C");
//	        System.out.println(map.get(null));
	        
//		 Map<String, Integer> map = new HashMap<>();
//	        map.put("Java", 1);
//	        map.put("Java", 2);
//	        map.put("Java", 3);
//	        System.out.println(map.size());
	        
//	        Map<String, String> map = new HashMap<>();
//	        String a = new String("Test");
//	        String b = new String("Test");
//	        map.put(a, "Value1");
//	        map.put(b, "Value2");
//	        System.out.println(map.size());
		
//		HashMap<Employee, String> map = new HashMap<>();
//        map.put(new Employee(101), "Scott");
//        map.put(new Employee(101), "Smith");
//        System.out.println(map.size());
		
//		Map<String, String> map = null;
//        map.put("A", "Apple");
//        System.out.println(map.size());
		
		
//		Map<String, Integer> map = new HashMap<>();
//        map.put("A", 1);
//        map.computeIfAbsent("A", k -> 5);
//        map.computeIfAbsent("B", k -> 10);
//        System.out.println(map);
		
//		Map<String, String> map = new HashMap<>();
//        map.put("key1", "value1");
//        map.computeIfAbsent("key1", k -> "newValue");
//        System.out.println(map.get("key1"));
		
		
//		Map<String, Integer> map = new HashMap<>();
//        System.out.println(map.computeIfAbsent("a", k -> 1));
//        System.out.println(map.computeIfAbsent("a", k -> 2));
		
		
//		 Map<Integer, String> map = new HashMap<>();
//	        map.computeIfAbsent(1, k -> null);
//	        System.out.println(map.containsKey(1));
		
//		Map<String, List<String>> map = new HashMap<>();
//        map.computeIfAbsent("fruits", k -> new ArrayList<>()).add("apple");
//        map.computeIfAbsent("fruits", k -> new ArrayList<>()).add("banana");
//        System.out.println(map.get("fruits"));
		
		
//		Map<Character, List<String>> map = new HashMap<>();
//
//        String[] cities = {"Hyderabad", "Ajmer", "Haryana", "Ahmedabad", "Haridwar"};
//
//        for (String city : cities) 
//        {
//            char firstChar = city.charAt(0);
//            map.computeIfAbsent(firstChar, k -> new ArrayList<>()).add(city);
//        }
//
//        System.out.println(map);
		
		
//		Map<Integer, List<String>> map = new HashMap<>();
//
//        String[] words = {"cat", "dog", "bird", "fish", "ant"};
//
//        for (String word : words) {
//            int len = word.length();
//            map.computeIfAbsent(len, k -> new ArrayList<>()).add(word);
//        }
//
//        System.out.println(map);

		
//		Map<Integer, List<String>> map = new HashMap<>();
//        String[] words = {"hi", "yes", "no", "tree"};
//
//        for (String word : words) {
//            map.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word);
//        }
//
//        System.out.println(map.get(2));
		
//		Map<String, List<String>> map = new HashMap<>();
//        map.computeIfAbsent("items", k -> null).add("value");
		
		
		
		
	}
	
}
	
//	class ToDos 
//	{
//	      String day;
//
//	      ToDos(String d) 
//	      {
//	           day = d;
//	      }
//
//	      public boolean equals(Object o) 
//	      {
//	            return ((ToDos) o).day == this.day;
//	      }
//
//		  //Comment hashcode method and see and analyse the result 
//	      public int hashCode() 
//	      { 
//	    	  return 9; 
//	      }
//	}

//class Employee 
//{
//    int id;
//
//    Employee(int id) 
//    {
//        this.id = id;
//    }
//}

