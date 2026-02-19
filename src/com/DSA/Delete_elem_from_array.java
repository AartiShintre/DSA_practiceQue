package com.DSA;

public class Delete_elem_from_array {

	public static void main(String[] args) {
		int [] arr = {10, 20, 30, 40, 50};
		int toDel = 20;
		int n = arr.length;
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] == toDel) {
				for(int j = i; j < arr.length-1; j++) {
					arr[j] = arr[j+1];
				}
				n--;
				break;
			}
		}
		  System.out.println("Array after deletion:");
	        for (int i = 0; i < n; i++) {
	            System.out.print(arr[i] + " ");
	        }
	}

}
