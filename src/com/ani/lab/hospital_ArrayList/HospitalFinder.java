package com.ani.lab.hospital_ArrayList;

import java.util.ArrayList;
import java.util.List;

public class HospitalFinder 
{
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Cardiac");
		list.add("ENT");
		list.add("Ortho"); 
		list.add("Pediatric"); 
		list.add("Gastro"); 
		
		Hospital h1 = new Hospital("YASHODA", list, "MATHEWS", "9848222222", "Sec");
		Hospital h2 = new Hospital("CRYSTINE", list, "ANI", "8765432345", "Hyd");
		
		
		
		HospitalService s = new HospitalService();
		
		int hospital = s.addHospital(h1);
		int hospital2 = s.addHospital(h2);
		
		System.out.println(s.getHospitals());
		
		System.out.println(s.getHospitalDetails(hospital2));
		
		
	}
}
