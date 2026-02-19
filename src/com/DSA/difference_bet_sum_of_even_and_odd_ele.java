package com.DSA;

public class difference_bet_sum_of_even_and_odd_ele {

	public static void main(String[] args) {
		int [] arr = {1, 2, 3, 4, 5, 6};
		int even = 0;
		int odd = 0;
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] % 2 == 0) {
				even = even + arr[i];
			}else {
				odd = odd + arr[i];
			}
		}
		int diff = even - odd;
		System.out.println(" difference_bet_sum_of_even_and_odd_ele "+diff);
	}

}
