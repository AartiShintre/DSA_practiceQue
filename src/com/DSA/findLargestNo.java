package com.DSA;

public class findLargestNo {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5, 2, 30, 11, 6};
		int largest = arr[0];
		for(int i= 0; i < arr.length; i++) {
			if(arr[i] > largest) {
				largest = arr[i];
			}
		}
		System.out.println(largest);

	}

}
