package com.DSA;

public class sort_arr {

	public static void main(String[] args) {
		int [] arr = {8, 4, 3, 0, 1, 6};
		for(int j = 0; j < arr.length-1; j++) {
		for(int i = 0; i < arr.length-1; i++) {
			if(arr[i] > arr[i+1]) {
				int temp = arr[i];
				arr[i] = arr[i+1];
				arr[i+1] = temp;
			}
		}
		}
//		for(int num : arr) {
//			System.out.println(num);
//		}
		for(int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

}