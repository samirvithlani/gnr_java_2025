package com.collection.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListDemo1 {

	
	public static void main(String[] args) {
		
		int userArray[] = {10,20,30};
		//array index
		List<Integer> users = new ArrayList<Integer>(); //[]
		//List<int[]> users2 =  Arrays.asList(userArray);
		List<Integer> users2 = new ArrayList<Integer>();
		users2.add(111);
		users2.add(222);
		users2.add(333);
		
		
		
		
		
		
		users.add(12);
		//[12]
		users.add(122);
		//[[12],[122]]
		users.add(25);
		users.add(1, 999);
		users.addAll(users2);
		
		
		System.out.println(users.size()); //3
		System.out.println(users.get(0));
		
		for(int i=0;i<users.size();i++) {
			System.out.println(users.get(i));
		}
		
		for(int i:users) {
			System.out.println(i);
		}
		
		
	}
}
