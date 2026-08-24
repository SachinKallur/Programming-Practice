package prgms;

import java.util.ArrayList;
import java.util.HashSet;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> list = new ArrayList<String>();
		list.add("Apple");
		list.add("Orange");
		list.add("Banana");
		list.add("Apple");
		list.add("Kiwi");
		list.add("Banana");

		System.out.println("Original List: " + list);

		// Remove duplicates using HashSet
		HashSet<String> set = new HashSet<String>(list);
		ArrayList<String> uniqueList = new ArrayList<String>(set);

		System.out.println("List after removing duplicates: " + uniqueList);

	}

}
