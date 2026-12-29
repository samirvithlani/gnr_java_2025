package com.collection.set;

import java.util.Arrays;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class SetDemo2 {

	public static void main(String[] args) {
		
		TreeSet<String> set = new TreeSet<String>();
		set.add("java");
		set.add("python");
		set.add("c");
		set.add("cpp");
		
		System.out.println(set);
		System.out.println(set.first());
		System.out.println(set.last());
		
		//navigation methods
		
		TreeSet<Integer> ts = new TreeSet<Integer>(Arrays.asList(10,20,30,40,1,2,67,76));
		System.out.println(ts);
		System.out.println(ts.lower(20));
		System.out.println(ts.floor(21));
		System.out.println(ts.higher(40));
		System.out.println(ts.ceiling(41));
		
//		System.out.println(ts.pollFirst());
//		System.out.println(ts.pollLast());
		System.out.println(ts);
		
		SortedSet<Integer> ss =  ts.headSet(11);
		System.out.println(ss);
		NavigableSet<Integer>ns =  ts.headSet(10, true);
		System.out.println(ns);
		
		ss = ts.tailSet(10);
		System.out.println(ss);
		ns = ts.tailSet(10, false);
		System.out.println(ns);
		
		ss = ts.subSet(1, 20);
		System.out.println(ss);
		
		ns = ts.subSet(1,true, 20, true);
		System.out.println(ns);
		
		ns = ts.descendingSet();
		System.out.println(ns);
		
		
		
		
		
		
	}
}
