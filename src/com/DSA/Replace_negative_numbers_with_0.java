package com.DSA;

public class Replace_negative_numbers_with_0 {

	public static void main(String[] args) {
		int [] arr = {1, 5, 6, -7, 4, -2};
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] < 0) {
				arr[i] = 0;
			}
		}

	
	for(int  num : arr) {
		System.out.print(num);
	}

}
}