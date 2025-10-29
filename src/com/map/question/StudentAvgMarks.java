package com.map.question;

import java.util.*;

public class StudentAvgMarks {
 	
		/*Problem:** Each `Student` has a list of subject marks. Find students whose
        **average marks < 50**, add 5 marks to each subject for those students, and
          collect the updated students into a new list. 
		 */
	public static void main(String[] args) {
		List<StudentMarks> students = Arrays.asList(
	            new StudentMarks("Abhi", Arrays.asList(40, 30, 50)),
	            new StudentMarks("Rahul", Arrays.asList(60, 70, 80)),
	            new StudentMarks("Jack", Arrays.asList(20, 25, 40)),
	            new StudentMarks("Ravi", Arrays.asList(45, 55, 35))
	        );
		
		

	}
}
class StudentMarks {
		String name;
	List<Integer> markes;

	

	public List<Integer> getMarkes() {
		return markes;
	}

	public void setMarkes(List<Integer> markes) {
		this.markes = markes;
	}

	public StudentMarks(String name, List<Integer> markes) {
		super();
		;
		this.name = name;
		this.markes = markes;
	}

	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "StudentMarks [name=" + name + ", markes=" + markes + "]";
	}

	

	

}