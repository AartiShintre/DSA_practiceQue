package com.DSA;

public class Find_index_of_an_element {

	public static void main(String[] args) {
		int [] arr = {10, 20, 30, 40, 50};
		int index = 20;
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] == index) {
				System.out.println("index found at "+i);
			}
		}

}
}