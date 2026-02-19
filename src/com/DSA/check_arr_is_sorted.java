package com.DSA;

public class check_arr_is_sorted {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3,};
		int count = 0;
		for(int i = 0; i < arr.length - 1; i++) {
			if(arr[i]> arr[i+1]) {
				count++;
			}
		}
		if(count == 0) {
			System.out.println("array is sorted");
		}else {
			System.out.println("array is not sorted");
		}
	}
}
