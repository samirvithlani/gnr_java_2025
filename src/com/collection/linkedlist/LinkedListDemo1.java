package com.collection.linkedlist;

import java.util.LinkedList;

public class LinkedListDemo1 {

	public static void main(String[] args) {
		
		LinkedList<String> list = new LinkedList<String>();
		list.add("raj");
		list.add(0, "parth");
		list.addFirst("kunal");
		list.addLast("ajay");
		list.offer("vijay");
		//offerFirst,offerLast
		//list.addAll(//list)
		
		//list.get(0)
		//list.getFirst();
		//list.getLast();
		list.peek();
		list.peekFirst();
		list.peekLast();
		//list.element();
		list.remove(); //first element
		//list.remove(0);
		///list.remove("")
		/// //removeFirst,removeLast
		list.poll();
		//list.set(0, null)
//		list.sort(null); comparator
		
		//list.subList(1, 3);
		list.reversed();
		
	}
}
