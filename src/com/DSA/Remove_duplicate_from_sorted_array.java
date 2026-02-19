package com.DSA;

public class Remove_duplicate_from_sorted_array {

	public static void main(String[] args) {
		int [] arr = {1, 2, 2, 3, 4, 4, 5, 6, 6};
		System.out.print(arr[0]+" ");
		for(int i = 1; i < arr.length; i++) {
			if(arr[i] != arr[i-1]) {
				System.out.print(arr[i]+ " ");
			}
		}
		
	}

}
