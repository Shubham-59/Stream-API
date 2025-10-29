package com.map.question;

import java.util.Arrays;
import java.util.List;

public class EmployeeTask {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(new Employee(101, "Abhi", 25, 40000),
				new Employee(102, "Ravi", 28, 45000), new Employee(103, "Neha", 24, 35000),
				new Employee(104, "Rahul", 30, 55000), new Employee(105, "Amit", 27, 42000),
				new Employee(106, "Sneha", 29, 48000), new Employee(107, "Karan", 32, 60000),
				new Employee(108, "Priya", 26, 39000), new Employee(109, "Rohit", 31, 53000),
				new Employee(110, "Meena", 23, 34000));
		// Get the employee age and name whose salary greater then = 50000
		employees.stream().filter(sal -> sal.getSalary() >= 50000).map(n -> n.getName() + "-" + n.getAge())
				.forEach(s -> System.out.println(s));
		//or
		employees.stream().filter(sal -> sal.getSalary() >= 50000).forEach(s->System.out.println(s.getName()+"-"+s.getAge()));
		// Increase the salary of every employee by 10%, and collect the updated
		// Employee list.

		
		
		// print all employees
		//employees.forEach(System.out::println);
	}
}

class Employee {
	private int id;
	private String name;
	private int age;
	private double salary;

	// Constructor
	public Employee(int id, String name, int age, double salary) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.salary = salary;
	}

	// Getters and Setters
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee{" + "id=" + id + ", name='" + name + '\'' + ", age=" + age + ", salary=" + salary + '}';
	}
}
