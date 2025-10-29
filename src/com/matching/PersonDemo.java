package com.matching;

import java.util.*;
import java.util.stream.Collectors;

public class PersonDemo {
	public static void main(String[] args) {

		Person p = new Person("Shubham", "India");
		Person p1 = new Person("Rahuk", "US");
		Person p2 = new Person("John", "Uk");
		Person p3 = new Person("Ak", "Japan");
		Person p4 = new Person("Monish", "China");
		Person p5 = new Person("GK", "Ingonesia");
		Person p6 = new Person("Kumar", "India");
		List<Person> list = Arrays.asList(p, p1, p2, p3, p4, p5, p6);
		boolean status = list.stream().anyMatch(n -> n.getCountry().equals("India"));
		System.out.println("Any Person belog to India" + "-" + status);
		boolean status2 = list.stream().anyMatch(z -> z.getCountry().equals("Australia"));
		System.out.println("Any Person belog to India" + "-" + status2);
		boolean status3 = list.stream().allMatch(x -> x.getCountry().equals("India"));
		System.out.println("All Person belog to India" + "-" + status3);

		boolean status4 = list.stream().noneMatch(x -> x.getCountry().equals("Mxico"));
		System.out.println("No Person belog to Maxico " + "-" + status4);

		// this is list of person find out the name of person who belongs to the India
		List<String> namePersonIndian = list.stream().filter(person -> person.getCountry().equals("India"))
				.map(x -> x.getName()).collect(Collectors.toList());
		System.out.println(namePersonIndian);
		// or print like this
		list.stream().filter(per -> per.getCountry().equals("India")).map(Person::getName).forEach(System.out::println);

		// this is list of person find out the name of person who belongs to the India
		// first person
		Optional<Person> findFirst = list.stream().filter(x -> x.getCountry().equals("India")).findFirst();
		if (findFirst.isPresent()) {
			System.out.println("Find First Name" + "---" + findFirst.get());
		}
		// System.out.println("Find First Name"+"---"+findFirst);
		Optional<Person> findAny = list.stream().filter(x -> x.getCountry().equals("India")).findAny();
		if (findAny.isPresent()) {
			System.out.println(findAny.get());
		}
		// i want sub collection where all Indian and i Don't want to print
//		If you want to store in List<Person> (full Person objects)
//		Then don’t use .map(...), 
//		because map changes the object type.
//		Just filter and collect without map:

		List<Person> namePersonIndia = list.stream().filter(person -> person.getCountry().equals("India"))
				.collect(Collectors.toList());
		System.out.println(namePersonIndia);

//		✅ Now the stream type stays Stream<Person>,
//		and the result is List<Person> — perfectly matched.
//
//		✅ If you want only names (Strings)
//
//		Then use .map(...) and store in List<String>

// Collect the name of person who belongs to India and store into the name collections
		List<String> indianNames = list.stream().filter(person -> person.getCountry().equals("India"))
				.map(Person::getName).collect(Collectors.toList());

	}
}

class Person {
	private String name;
	private String country;

	// Constructor
	public Person(String name, String country) {
		this.name = name;
		this.country = country;
	}

	// Getter for name
	public String getName() {
		return name;
	}

	// Setter for name
	public void setName(String name) {
		this.name = name;
	}

	// Getter for country
	public String getCountry() {
		return country;
	}

	// Setter for country
	public void setCountry(String country) {
		this.country = country;
	}

	// toString method for easy printing
	@Override
	public String toString() {
		return "Person{name='" + name + "', country='" + country + "'}";
	}
}