package com.filter.question;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProductFilter {
	public static void main(String[] args) {
		List<Product> list = new ArrayList<>();
		list.add(new Product(10, "Mobile", 80000));
		list.add(new Product(20, "Charger", 40000));
		list.add(new Product(40, "Fridge", 50000));
		list.add(new Product(60, "Speaker", 70000));
		list.add(new Product(70, "Charger", 20000));
		list.add(new Product(80, "Laptop", 30000));
		list.add(new Product(120, "Player", 90000));
		list.add(new Product(14, "Tv", 84000));
		
		//find the product less then 40000
		List<Product> priceLess40k=list.stream().filter(p-> p.getPrice()>=40000).collect(Collectors.toList());
		System.out.println(priceLess40k);
		priceLess40k.forEach(x->System.out.println(x));
	}
}

class Product {
	private int pid;

	public Product(int pid, String pname, int price) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.price = price;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	private String pname;
	private int price;

	@Override
	public String toString() {
		return "Product [pid=" + pid + ", pname=" + pname + ", price=" + price + "]";
	}
}