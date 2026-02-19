package com.DSA;

public class Print_duplicate_elements {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 3, 2};
		for(int i = 0; i < arr.length; i++) {
			for(int j = i+1; j < arr.length; j++) {
				if(arr[i] == arr[j]) {
					System.out.print(" Duplicate Elements are : "+arr[i]);
				}
			}
		}

	}

}
