package com.grouping;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class GroupingExample {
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
	Map<String ,List<Person>> mapData=list.stream().collect(Collectors.groupingBy(x->x.getCountry()));
    for (Map.Entry<String, List<Person>> entry : mapData.entrySet()) {
        System.out.println("Country: " + entry.getKey());
        for (Person p : entry.getValue()) {
            System.out.println("  " + p);
        }
    }
    System.out.println("01-Group employees by department");
  //  list.stream().collect(Collectors.groupingBy(x->x.getCountry()))
}
	
}
/*1️⃣ Group employees by department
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