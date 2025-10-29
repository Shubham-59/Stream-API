package com.grouping;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ALLLogic {
	public static void main(String[] args) {
		List<Employee> list = Arrays.asList(new Employee(101, "Rohit", "HR", 45000, 28, "Pune", "Executive", 4),
				new Employee(104, "Aman", "IT", 90000, 32, "Mumbai", "Developer", 8),
				new Employee(111, "Sakshi", "Finance", 60000, 26, "Delhi", "Analyst", 3),
				new Employee(103, "Neha", "IT", 95000, 29, "Pune", "Developer", 6),
				new Employee(105, "Manoj", "HR", 40000, 35, "Delhi", "Manager", 10),
				new Employee(108, "Kiran", "Admin", 35000, 30, "Bangalore", "Assistant", 5),
				new Employee(109, "Jay", "IT", 85000, 27, "Chennai", "Developer", 5),
				new Employee(108, "Deepa", "Finance", 70000, 31, "Mumbai", "Senior Analyst", 7),
				new Employee(120, "Sneha", "IT", 75000, 25, "Pune", "Tester", 3),
				new Employee(110, "Rahul", "Admin", 37000, 29, "Delhi", "Coordinator", 4),
				new Employee(121, "Arjun", "Finance", 82000, 33, "Bangalore", "Manager", 9),
			    new Employee(122, "Meena", "HR", 50000, 28, "Mumbai", "Recruiter", 4),
			    new Employee(123, "Varun", "IT", 98000, 34, "Hyderabad", "Team Lead", 10),
			    new Employee(124, "Tina", "Finance", 88000, 29, "Delhi", "Consultant", 6),
			    new Employee(125, "Pooja", "Admin", 40000, 27, "Pune", "Executive", 3),
			    new Employee(126, "Rohit", "Sales", 67000, 31, "Chennai", "Sales Executive", 7),
			    new Employee(127, "Anita", "Sales", 71000, 30, "Pune", "Sales Lead", 8),
			    new Employee(128, "Vikram", "IT", 105000, 36, "Mumbai", "Architect", 12),
			    new Employee(129, "Nisha", "HR", 45000, 26, "Delhi", "Assistant HR", 2),
			    new Employee(130, "Gaurav", "Finance", 91000, 32, "Pune", "Financial Advisor", 8),
			    new Employee(131, "Kunal", "Admin", 38000, 25, "Mumbai", "Office Support", 2));
		
		
		System.out.println("*1️⃣ Group employees by department");
		Map<String,List<Employee>> depWiseEmp=list.stream().collect(Collectors.groupingBy(x->x.getDepartment()));
		depWiseEmp.forEach((k,v)->System.out.println(k+"-"+v));
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("*2 Group employees by department and count how many in each");
		Map<String,Long> depCount=list.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
		depCount.forEach((k,v)-> System.out.println(k+"----"+v));
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("*3 Group employees by department and calculate average salary");
		Map<String,Double> empSalaryAvg=list.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
		empSalaryAvg.forEach((k,v)-> System.out.println(k+"---"+v));
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("*4 Group employees by department and collect only their names");
		Map<String, List<String>>namesByDept =list.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.mapping(Employee::getName, Collectors.toList())));
		namesByDept.forEach((dept, names) -> System.out.println(dept + " -> " + names));
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("*4 Group employees by department and collect only their names");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		/*
		 * 🔍 1️⃣ What is Collectors.mapping()?
		 * Collectors.mapping() is a downstream collector. It is used inside another
		 * collector (like groupingBy, partitioningBy, etc.) to transform elements
		 * before collecting them.
		 * 👉 In simple words:
		 * It allows you to map (convert) each element in the group to something else
		 * (e.g., extract names, cities, etc.) before collecting them into a list, set,
		 * etc.
		 * 🧠 2️⃣ Basic Syntax Collectors.mapping(mapperFunction, downstreamCollector)
		 * 📘 Where: Part Meaning mapperFunction A function that transforms each element
		 * (e.g., Employee::getName) downstreamCollector The collector that defines how
		 * to collect the mapped results (e.g., Collectors.toList(), Collectors.toSet())
		 * ⚙️ 3️⃣ Example with Explanation Code: Map<String, List<String>> namesByDept =
		 * list.stream() .collect(Collectors.groupingBy(Employee::getDepartment,
		 * Collectors.mapping(Employee::getName, Collectors.toList())));
		 * Step-by-step breakdown:
		 * 1️⃣ Outer Collector: Collectors.groupingBy(Employee::getDepartment, ...) →
		 * Groups employees by department (key = department name)
		 * 2️⃣ Inner Collector (mapping): Collectors.mapping(Employee::getName,
		 * Collectors.toList()) → Inside each department group:
		 * Takes each Employee
		 * Applies Employee::getName (extracts name)
		 * Collects all names into a List<String>
		 * 3️⃣ Final Result Type: Map<String, List<String>>
		 * Key → Department name
		 * Value → List of employee names in that department
		 * 
		 */
		
}
}
	/*
	2️⃣ Group employees by department and count how many in each
	3️⃣ Group employees by department and calculate average salary
	4️⃣ Group employees by department and collect only their names
	5️⃣ Group employees by department and find total salary
	6️⃣ Group employees by department and find highest-paid employee
	7️⃣ Group employees by department and find lowest-paid employee
	8️⃣ Group employees by department and city (multi-level grouping)
	9️⃣ Group employees by city and then by department
	🔟 Group employees by experience range (e.g., <5 yrs, 5–10 yrs, >10 yrs)
	11️⃣ Group employees by designation (job title)
	12️⃣ Group employees by department and calculate total + average + count salary stats
	13️⃣ Group employees by department using Collectors.summarizingDouble()
	14️⃣ Group employees by department but store results in TreeMap (sorted keys)
	15️⃣ Group employees by department and get list of unique cities they work in
	16️⃣ Group employees by department and filter only departments with more than 2 employees
	17️⃣ Group employees by department and list names sorted by salary within each department
	18️⃣ Group employees by department and count employees earning more than 50,000
	19️⃣ Group employees by city and find average age of employees per city
	20️⃣ Group employees by gender and find highest-paid in each group
	 * 
	 */

class Employee {
	private int id;
	private String name;
	private String department;
	private double salary;
	private int age;
	private String city;
	private String designation;
	private int experience; // in years

	public Employee(int id, String name, String department, double salary, int age, String city, String designation,
			int experience) {
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
		this.age = age;
		this.city = city;
		this.designation = designation;
		this.experience = experience;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getDepartment() {
		return department;
	}

	public double getSalary() {
		return salary;
	}

	public int getAge() {
		return age;
	}

	public String getCity() {
		return city;
	}

	public String getDesignation() {
		return designation;
	}

	public int getExperience() {
		return experience;
	}

	@Override
	public String toString() {
		return id + " | " + name + " | " + department + " | " + salary + " | " + age + " | " + city + " | "
				+ designation + " | " + experience + " yrs";
	}
}