package com.slicing;

import java.util.Arrays;
import java.util.List;

public class DemoDistinc {
public static void main(String[] args) {
	List<String> javaCourse = Arrays.asList("Core", "Advance Java", "Springboot", "Microservice","JDBC","Hibernate","Collections"+"MVC pattern");
	//get 1st 4 record
	javaCourse.stream().limit(4).forEach(s->System.out.println(s));
	javaCourse.stream().skip(4).forEach(s->System.out.println(s));
	
	List<String> UICourse = Arrays.asList("HTML", "CSS", "CSS", "ReactJS","HTML","JS","Nodejs"+"Js");
	//
	UICourse.stream().distinct().distinct().forEach(s->System.out.println(s));
}
}
