package com.DSA;

public class smallestNo {

	public static void main(String[] args) {
		int [] arr = {8, 4, 3, 0, 1, 6};
		int smallest =  arr[0];
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] < smallest) {
				smallest = arr[i];
			}
		}
		System.out.println(smallest);
	}

}
