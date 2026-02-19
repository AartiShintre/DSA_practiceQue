package com.DSA;

public class Insert_ele_at_specific_position {

	public static void main(String[] args) {
		int [] arr = {1, 2, 3, 4, 5};
		int pos = 3;
		int ele = 93;
		for(int i = 0; i < arr.length; i++) {
			if(i == pos) {
				arr[i] = ele;
			}
		}
		for(int num : arr) {
			System.out.print(num + " ");
		}

	}

}
