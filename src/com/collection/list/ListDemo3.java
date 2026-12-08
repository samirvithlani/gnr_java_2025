package com.collection.list;

import java.util.ArrayList;
import java.util.List;

public class ListDemo3 {

	public static void main(String[] args) {
		
		
		List<List<String>> school = new ArrayList<List<String>>();
		//l1 
		List<String> class1 = new ArrayList<String>();
		class1.add("stu1");
		class1.add("stu11");
		List<String> class2 = new ArrayList<String>();
		class2.add("stu2");
		class2.add("stu2");
		
		school.add(class1);
		school.add(class2);
		
		
		for(List<String> cl :school) {
			for(String s : cl) {
				System.out.print(" "+s);
			}
			System.out.println();
		}
		
		
		
	}
}
