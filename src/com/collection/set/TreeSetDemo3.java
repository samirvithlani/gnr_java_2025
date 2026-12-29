package com.collection.set;

import java.util.TreeSet;

class Student{
	int id;
	String name;
	public Student(int id, String name) {
	
		this.id = id;
		this.name = name;
	}
	
	@Override
	public String toString() {

		
		return id + " "+name;
		
	}
	
}

public class TreeSetDemo3 {

	public static void main(String[] args) {
		
		//TreeSet<Student> ts = new TreeSet<Student>((s1,s2)->s1.id-s2.id);
		//TreeSet<Student> ts = new TreeSet<Student>((s1,s2)->s1.id-s2.id);
		TreeSet<Student> ts = new TreeSet<Student>((s1,s2)->s1.name.compareTo(s2.name));
		ts.add(new Student(11,"raj"));
		ts.add(new Student(2,"jaya"));
		ts.add(new Student(1,"neha"));
		
		System.out.println(ts);
	}
}
