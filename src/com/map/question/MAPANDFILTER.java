package com.map.question;

import java.util.*;
import java.util.stream.Collectors;

public class MAPANDFILTER {
	/*
	 * You have a list of students with their marks. You need to:
	 * Filter those who failed (marks < 30)
	 * Increase their marks by 5%
	 * Store the updated students into a new list
	 * Display that new list
	 */
	public static void main(String[] args) {
		List<Student> students = Arrays.asList(new Student(1, "Amit", 35), new Student(2, "Rohit", 50),
				new Student(3, "Sneha", 29), new Student(4, "Priya", 70), new Student(5, "Ravi", 25));
		System.out.println(students);
		
		List<Student> updatedMarkes =students.stream().filter(marks->marks.getMarks()<=30)
		.map(marks->
		{marks.setMarks(marks.getMarks()+marks.getMarks()*0.5);
		return marks;})
		.collect(Collectors.toList());
		//System.out.println(updatedMarkes);
		updatedMarkes.forEach(System.out::println);
		
		//Safer (Immutable) Alternative
		//If you don’t want to affect the original list:
		
		List<Student> updatedStudents = students.stream()
			    .filter(s -> s.getMarks() < 40)
			    .map(s -> new Student(s.getId(), s.getName(), s.getMarks() * 1.05))
			    .collect(Collectors.toList());
		System.out.println("Orignal Student"+" "+students);
		System.out.println("Update student Marks student Object"+updatedStudents);
		
//			Here you:
//			•	Create a new Student with increased marks
//			•	Keep the original students unchanged


				
              
	}
	
}

class Student {
	private int id;
	private String name;
	private double marks;

	public Student(int id, String name, double marks) {
		this.id = id;
		this.name = name;
		this.marks = marks;
	}

	// Getters and Setters
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Student{id=" + id + ", name='" + name + "', marks=" + marks + "}";
	}
}