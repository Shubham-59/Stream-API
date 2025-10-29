package com.filter.question;

import java.util.*;
import java.util.stream.Collectors;

public class Demo {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 30, 40, 50, 80, 23, 45, 67, 87, -44, -20);
		// print even number and not negative
		list.stream().filter(x -> x % 2 == 0 && x > 0).forEach(x -> System.out.println(x));
		// find out even number and add into new collection
		List<Integer> evenList = list.stream().filter(x -> x % 2 == 0 && x > 0).collect(Collectors.toList());
		System.out.println(evenList);//
		evenList.forEach(x -> System.out.println("even" + " " + x));

		// filter null value form the collection
		List<String> list1 = Arrays.asList("shubham", "", "ak", "", "Abhi", "Rahul", "", "Monu");
		System.out.println("Filer name null into collection");
		List<String>result=list1.stream().filter(name->name!="").collect(Collectors.toList());
		System.out.println(result);
		list1.stream().filter(name->name!="").forEach(name->System.out.println(name));

	}
}
