package com.collection.set;

import java.util.Set;
import java.util.TreeSet;

public class SetDemo1 {

	
	public static void main(String[] args) {
		
		//trreeset tree DS:RED-black 
		Set<String> set = new TreeSet<String>();
		set.add("java");
		set.add("python");
		set.add("c");
		set.add("cpp");
		
		System.out.println(set);
		
//		for(String s:set) {
//			System.out.println(s);
//		}
		
		
		System.out.println(set.size());
		System.out.println(set.contains("cpp"));
		//set.clear();
		System.out.println(set.remove("java"));
		
		
	}
}
