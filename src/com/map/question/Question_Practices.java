package com.map.question;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Question_Practices {
	public static void main(String[] args) {
// Question 01 - Given a list of integers, create a new list where each number is
//		 * multiplied by 2. Print the new list
		List<Integer> numbers = Arrays.asList(5, 10, 15, 20);
		List<Integer> multiplyBy2 = numbers.stream().map(x -> x * 2).collect(Collectors.toList());
		System.out.println(multiplyBy2);
		for (Integer num : multiplyBy2) {
			System.out.println(num);
		}
		/*
		 * 2Problem:** Given a list of integers, multiply each number by 2 and also
		 * print each number being processed inside the lambda. Collect the results into
		 * a new list.
		 */

		List<Integer> updatedList = numbers.stream().map(x -> {
			System.out.println("Processing the Data" + x);
			return x * 2;
		}).collect(Collectors.toList());
		System.out.println("Question 02 Result" + "  " + updatedList);

//Problem: 03 Given a list of integers, filter only numbers greater than 20,
//	 * multiply each by 5, and collect the results into a new list.
		List<Integer> list = Arrays.asList(10, 25, 40, 5, 100);
		List<Integer> multiplyBy05 = list.stream().filter(n -> n > 20).map(n -> n * 5).collect(Collectors.toList());
		System.out.println("No Multiply by 05" + " " + multiplyBy05);

		// Problem: 04 Given a list of integers, multiply each number by 2. If the
		// result
		// is divisible by 2, add 10 to it. Collect the results into a new list
		List<Integer> li = Arrays.asList(2, 3, 4, 5, 6);
		List<Integer> maplist = li.stream().map(z -> z * 2).filter(z -> z % 2 == 0).map(z -> z + 10)
				.collect(Collectors.toList());
		System.out.println("prb 04" + " " + maplist);
		
		  List<Integer> finalList = li.stream() .map(z -> { z = z * 3; return (z % 2 ==
		  0) ? z + 10 : z; }) .collect(Collectors.toList());
		 /* -----------------------------------------------------------------------------
		
		 * -----------------------------------------------------------------------------
		 * ---- 05.In Given List Filter out negative numbers 2. Multiply remaining
		 * numbers by 4 (3)-> Keep only numbers greater than 50 (4)-> Collect into a new
		 * list
		 */
		List<Integer> li2 = Arrays.asList(10, -5, 15, -20, 30, 40);
		List<Integer> updateddata = li2.stream().filter(z -> z > 0).map(z -> z * 4).filter(z -> z > 40)
				.collect(Collectors.toList());
		System.out.println(updateddata);
		// Print `"Processing: <number>"` 2. Multiply by 2 3. If divisible by 3,
		// subtract 5 4. Collect all final numbers into a new list
		
		
		
		
		
		
	}
}
