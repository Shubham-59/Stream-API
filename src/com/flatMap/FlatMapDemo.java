package com.flatMap;

import java.util.*;
import java.util.stream.Stream;

public class FlatMapDemo {
	public static void main(String[] args) {
		List<String> javaCourse = Arrays.asList("Core", "Advance Java", "Springboot", "Microservice");
		List<String> UICourse = Arrays.asList("HTML", "CSS", "Angular", "ReactJS");
		List<List<String>> courseCollection = new ArrayList<>();
		courseCollection.add(UICourse);
		courseCollection.add(javaCourse);
		// or we can write like this also
		List<List<String>> cList = Arrays.asList(javaCourse, UICourse);
		System.out.println(courseCollection);
		for (List<String> courses : courseCollection) {
			System.out.println(courses);
		}
		// Flat Map
		Stream<String> flatMAP = courseCollection.stream().flatMap(s -> s.stream());
		flatMAP.forEach(s -> System.out.println(s));
	}
}
