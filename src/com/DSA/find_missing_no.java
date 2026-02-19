package com.DSA;

public class find_missing_no {

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7};
        int end = 8;
        for(int i = 1; i <= end; i++) {
        	boolean found = false;
        	for(int j = 0; j < arr.length; j++) {
        		if(arr[j] == i) {
        			found = true;
        			break;
        		}
        	}
        		if(!found) {
        			System.out.print(i+" ");
        		
        	}
        }
      
    }
}
