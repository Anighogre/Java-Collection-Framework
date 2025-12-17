package com.ani.lab_serialization_deserialization2;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Student  implements Serializable
{
	private int studentId;
	private String studentName;
	private double studentFees;
	private LocalDate dateOfAdmission;
	
	static ArrayList<Student> noOfStudents;
	
	
	private Student(int studentId, String studentName, double studentFees, LocalDate dateOfAdmission) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentFees = studentFees;
		this.dateOfAdmission = dateOfAdmission;
		this.noOfStudents = null;
	}
	
	
	public static Student getStudentObject()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Student id :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter Student name :");
		String name = sc.nextLine();
		
		System.out.println("Enter Student Fees :");
		double fees = Double.parseDouble(sc.nextLine());
		
		LocalDate date = LocalDate.now();
		
		return new Student(id, name, fees, date);
	}


	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", studentFees=" + studentFees
				+ ", dateOfAdmission=" + dateOfAdmission + "]";
	}
	
}
