package com.collection.list;

import java.util.ArrayList;
import java.util.List;

class Student{
	
	int id;
	String sname;
	float pers;
	
	public Student(int id,String sname,float per) {
		
		this.id = id;
		this.sname = sname;
		this.pers = per;
	}
	
}

public class CListDemo4 {

	
	public static void main(String[] args) {
		
		Student s1 = new Student(1,"ram",89.90f);
		//s1.id = alternative param 
		List<Student> students = new ArrayList<Student>();
		students.add(s1);
		students.add(new Student(2, "ajay", 78f));
		students.add(new Student(3, "jay", 66f));
		students.add(new Student(4, "raj", 90.23f));
		
		for(Student s : students) {
			System.out.println(s.id+ " "+s.sname+" "+s.pers);
		}
		
	}
}
