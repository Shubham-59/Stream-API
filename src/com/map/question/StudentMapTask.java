package com.map.question;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StudentMapTask {
//01 Task -> Problem:** Given a list of `Student` objects with `name` and `marks`,
//	 * find all students who failed (`marks < 40`), increase their marks by 5%, and
//	 * collect the modified students into a new list.
	public static void main(String[] args) {
		List<Students> list = Arrays.asList(new Students(10, "Abhi", 40), new Students(20, "Rahul", 50),
				new Students(30, "Jack", 20), 
				new Students(40, "Ravi", 10), 
				new Students(50, "Akesh", 80),
				new Students(60, "RK", 55), 
				new Students(70, "DK", 26), 
				new Students(80, "Abhi", 90)

		);
//		List<Students> marksUpdated = list.stream().filter(m -> m.markes < 40).map(m -> {
//
//			m.markes = (int) (m.markes + m.markes * 2);
//			return m;
//		}).collect(Collectors.toList());
//
//		System.out.println(marksUpdated);

//02 task ->
//	 * Problem:** Given a list of `Student` objects, create a **new list of new
//	 * Student objects** where failed students (`marks < 40`) get marks increased by
//	 * 5%. The original list must remain unchanged.

//		List<Students> immutable = list.stream().filter(m -> m.markes < 40).map(m ->
//
//		m = new Students(m.id, m.name, (int) (m.markes * 2))).collect(Collectors.toList());

		/*
		 * Problem:** Given a list of `Student` objects, add a 10% bonus to each
		 * student’s marks and collect the **names** of students who scored more than 50
		 * after the bonus.
		 */
		List<String> nameStudent = list.stream().map(z -> {
			z.setMarkes((int) (z.getMarkes() * 1.10));
			return z;

		}).filter(z->z.getMarkes()>50).map(Students::getName)
		.collect(Collectors.toList());
		System.out.println("names** of students who scored more than 50\r\n"+nameStudent);//[Rahul, Akesh, RK, Abhi] for that Comment rest code 
          //immutable version
		
		List<String> immStudent=list.stream().map(z->{
			new Student(z.getId(),z.getName(),z.getMarkes());
			return z;
		}).filter(z->z.getMarkes()>50).map(Students::getName).collect(Collectors.toList());
		
		System.out.println("✅ Names of students who scored more than 50 after bonus:"+immStudent);
        System.out.println("🔹 Original list remains unchanged: ");
        list.forEach(System.out::println);
        	
		
     
	}

}

class Students {
	int id;
	String name;
	int markes;

	public Students(int id, String name, int markes) {
		super();
		this.id = id;
		this.name = name;
		this.markes = markes;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMarkes() {
		return markes;
	}

	public void setMarkes(int markes) {
		this.markes = markes;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", markes=" + markes + "]";
	}

}