package com.DSA;

public class Find_maximum_difference_between_two_elements {
	public static void main(String[] args) {
		int [] arr = {9, 2, 5, 3, 6, 4, 1};
		int diff = 0;
		for(int i = 0; i < arr.length; i++) {
			for(int j = i+1; j < arr.length; j++) {
				int var = arr[i] - arr[j];
				if(var > diff) {
					diff = var;
				}
			}
		}
		System.out.println(diff);
	}
}
