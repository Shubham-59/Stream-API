package com.map.question;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDemo {
	public static void main(String[] args) {
				List<String> list = Arrays.asList("Shubham", "Rakesh", "Ak", "Ram", "Abhi", "Rahul", "Monu");
		// task 04 - Print the name with its length which are starting with "A"
				List<Object> nameWithLength = list.stream().filter(n -> n.startsWith("A")).map(n -> n + " " + n.length())
						.collect(Collectors.toList());
				System.out.println("Name With Length start with A" + "--" + nameWithLength);//Name With Length start with A  [Ak 2, Abhi 4]
				list.stream().filter(n -> n.startsWith("A")).map(n -> n + " " + n.length())
						.forEach(x->System.out.println(x));
 				
	 // convert all the collection into uppercase and store in new list
		List<String> uppserCaseList = new ArrayList<>();
		for (String st : list) {
			String upperaCase = st.toUpperCase();
			uppserCaseList.add(upperaCase);
			// System.out.println(upperaCase);
		}
		uppserCaseList.forEach(x -> System.out.println(x));
		// Java 8
		// map -> its the the Function Interface map(Function<? super String, ? extends
		// String> mapper)
		// java.util.stream.Collectors =Collectors
		// and its is - public final class Collectors - final class hai ye its method
		// toList hai
		System.out.println("Java 08 ");
		List<String> upperCase = list.stream().map(x -> x.toUpperCase()).collect(Collectors.toList());
		// find the length of each stream
		list.stream().mapToInt(z -> z.length()).forEach(x -> System.out.println("Lenghh of String" + " " + x));
		System.out.println(upperCase);

		// Task 02 Find the length of each string and store into new collection
		// old way
		System.out.println("Lenght of string store in new collection");
		List<Integer> lenght = new ArrayList<>();
		for (String name : list) {
			lenght.add(name.length());
		}
		System.out.println(lenght);
		// java 8
		System.out.println("Lenght of string store in by java 08 new collection");
		List<Integer> sl = list.stream().map(l -> l.length()).collect(Collectors.toList());

		System.out.println(sl);

		// task 3 list of number multiply by 2 and store in new collection

		List<Integer> list1 = Arrays.asList(10, 30, 40, 50, 80, 23, 45, 67, 87, -44, -20);
		// old
		for (Integer num : list1) {
			int res = num * 3;
			System.out.println(res);
		}
		System.out.println("Jva 8 multiply by 03");
		List<Integer> numberBy3multiply = list1.stream().map(x -> x * 3).collect(Collectors.toList());
		System.out.println(numberBy3multiply);

		
	}
}
