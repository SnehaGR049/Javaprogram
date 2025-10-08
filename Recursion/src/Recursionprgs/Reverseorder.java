package Recursionprgs;

import java.util.Arrays;
import java.util.Collections;

public class Reverseorder {
	public static void main(String[] args) {
		Integer arr[]= {9,2,5,7,8,6};
		Arrays.sort(arr,0,3);
		Arrays.sort(arr,Collections.reverseOrder());
		System.out.println(Arrays.toString(arr));
	}
}

