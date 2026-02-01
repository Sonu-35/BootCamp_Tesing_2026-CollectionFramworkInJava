package com.coforge.list;

import java.util.ArrayList;

public class arrayList {

	public static void main(String[] args) {
		
		ArrayList<String> obj1 = new ArrayList<String>();
		obj1.add("Selenium Webdriver");
		obj1.add("QTP");
		obj1.add("Postman");
		obj1.add("JMeter");
		obj1.add("Appium");
		
		String output = obj1.get(2);
		System.out.println("The output is: " + output);
		System.out.println("============");
		
		System.out.println("Elements are: " + obj1);
		System.out.println("============");
		
		int ListSize = obj1.size();
		for(int i = 0; i < ListSize; i++) {
			System.out.println("Element in ArrayList " + obj1.get(i));
		}
		
		System.out.println("============");
		
		for(String v: obj1) {
			System.out.println("Element is: " + v);
		}
		

	}

}
