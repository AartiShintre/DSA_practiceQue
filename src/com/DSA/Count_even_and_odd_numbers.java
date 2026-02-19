package com.DSA;

public class Count_even_and_odd_numbers {

	public static void main(String[] args) {
		int [] arr = {1 ,2, 3, 4, 5, 6};
		int count = 0;
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] % 2== 0) {
				count++;
			}
		}
		int odd = arr.length - count;
		System.out.println("The even no are"+count);
		System.out.println("The odd no are"+odd);
	}

}
