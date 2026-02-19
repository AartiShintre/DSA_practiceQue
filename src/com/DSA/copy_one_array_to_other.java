package com.DSA;

public class copy_one_array_to_other {
	public static void main(String[] args) {
		int [] arr = {1, 2, 3, 4, 5};
		int [] arr2 = new int[arr.length];
		for(int i = 0; i < arr.length; i++) {
			arr2[i] = arr[i];
		}
		for(int num : arr2) {
			System.out.print(num+ " ");
		}
		
	}
}
