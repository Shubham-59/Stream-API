package com.min.max;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MinMaxAverageDemo {
	public static void main(String[] args) {
		Person p1 = new Person(1, "Shubham", "India", 50000, "shubham@gmail.com", "9876543210",
				LocalDate.of(2022, 5, 10));
		Person p2 = new Person(2, "Rahul", "US", 60000, "rahul@gmail.com", "9123456780", LocalDate.of(2021, 3, 15));
		Person p3 = new Person(3, "John", "Us", 55000, "john@gmail.com", "9988776655", LocalDate.of(2020, 11, 5));
		Person p4 = new Person(4, "Ak", "UK", 47000, "ak@gmail.com", "9001122334", LocalDate.of(2023, 2, 20));
		Person p5 = new Person(5, "Monish", "Uk", 48000, "monish@gmail.com", "9090909090",
				LocalDate.of(2024, 1, 10));
		Person p6 = new Person(6, "GK", "Indonesia", 52000, "gk@gmail.com", "9999999999", LocalDate.of(2021, 9, 25));
		Person p7 = new Person(7, "Kumar", "India", 58000, "kumar@gmail.com", "8888888888", LocalDate.of(2022, 8, 18));

		// Create list
		List<Person> list = Arrays.asList(p1, p2, p3, p4, p5, p6, p7);
		// Task -> write a program to get max, min ,avg salary of employee
		Optional<Person> sal = list.stream().max((a, b) -> Double.compare(a.getSalary(), b.getSalary()));
		System.out.println(sal);

		// 2nd way
		Optional<Person> highestSalaryPerson = list.stream().max(Comparator.comparing(Person::getSalary));

		highestSalaryPerson.ifPresent(System.out::println);

		// 3rd -> If you just want the max salary value, not the whole person:
		double maxSalary = list.stream().mapToDouble(Person::getSalary).max().orElse(0.0);
		System.out.println("Max Salary: " + maxSalary);

		// Print list
		// list.forEach(System.out::println);

		//
		Stream<Person> stream = Stream.of(p1, p2, p3, p4, p5, p6, p7);
		// if we created like this and we perform 1 operation on this stream only then
		// we cant perform 2nd operation on same
		Optional<Person> salaryHigh = list.stream().collect(Collectors.maxBy(Comparator.comparing(x -> x.getSalary())));
		if (salaryHigh.isPresent()) {
			salaryHigh.get().getSalary();
		}
		Optional<Person> salaryHigh1 = list.stream().collect(Collectors.maxBy(Comparator.comparing(Person::getSalary)));

		if (salaryHigh1.isPresent()) {
			System.out.println("Highest salary: " + salaryHigh.get().getSalary());
			System.out.println("Person details: " + salaryHigh.get());
		}
		// min
		Optional<Person> minSalary = list.stream().collect(Collectors.minBy(Comparator.comparing(Person::getSalary)));
		System.out.println(minSalary);
		// avg
		Double avgSalary = list.stream().collect(Collectors.averagingDouble(x -> x.getSalary()));
		System.out.println("Avg price" + "" + avgSalary);
	}
}

class Person {
	private int id;
	private String name;
	private String country;
	private double salary;
	private String email;
	private String phoneNo;
	private LocalDate joinDate;

	// Full constructor
	public Person(int id, String name, String country, double salary, String email, String phoneNo,
			LocalDate joinDate) {
		this.id = id;
		this.name = name;
		this.country = country;
		this.salary = salary;
		this.email = email;
		this.phoneNo = phoneNo;
		this.joinDate = joinDate;
	}

	// Getters and setters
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

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public LocalDate getJoinDate() {
		return joinDate;
	}

	public void setJoinDate(LocalDate joinDate) {
		this.joinDate = joinDate;
	}

	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", country=" + country + ", salary=" + salary + ", email="
				+ email + ", phoneNo=" + phoneNo + ", joinDate=" + joinDate + "]";
	}
}