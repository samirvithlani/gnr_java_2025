package com.collection.list;

import java.util.ArrayList;
import java.util.List;

public class ListDemo2 {

	public static void main(String[] args) {
		
		List<String> emps = new ArrayList<String>();
		emps.add("rahul");
		emps.add("ram");
		emps.add("raj");
		emps.add("ravan");
		emps.addFirst("ramnik");
		emps.addLast("rekha");
		
		//emps.clear();
		System.out.println(emps.contains("ram"));
		System.out.println(emps.getFirst());
		System.out.println(emps.getLast());
		
		System.out.println(emps.indexOf("ravan"));
		System.out.println(emps.lastIndexOf("raj"));
		System.out.println("removing..."+emps.remove(2));
		//System.out.println(emps.remove("rahul"));
		//System.out.println(emps.remo);
		emps.set(3, "updated");
		
		for(String s:emps) {
			System.out.println(s);
		}
		
	}
}
