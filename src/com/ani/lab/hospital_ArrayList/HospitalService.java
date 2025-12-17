package com.ani.lab.hospital_ArrayList;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class HospitalService 
{
	
	ArrayList<Hospital> al = new ArrayList<Hospital>();
	
	public int addHospital(Hospital hospital)
	{
		int code = (int)(Math.random() * 900) + 100;
		hospital.setHospitalCode(code);
		
		al.add(hospital);
		
		return code;
	}
	
	public Map<Integer, String> getHospitals()
	{
		Map<Integer, String> map = new HashMap<Integer, String>();
		
		for(Hospital h : al)
		{
			map.put(h.getHospitalCode(), h.getHospitalName());
		}
		return map;
	}
	
	public Hospital getHospitalDetails(int hospitalCode)
	{
		Hospital hs = null;
		for(Hospital h : al)
		{
			if(h.getHospitalCode() == hospitalCode)
			{
				return hs = h;
			}
		}
		return hs;
	}
	
	
}
