package Recursionprgs;

import java.util.Arrays;

public class Mergesort {
	public static void printArr(int arr[]) {
		for(int i=0 ; i<arr.length; i++) {
		System.out.println(arr[i]+" ");
	}
		System.out.println();
	}
	public static void mergeSort(int []arr,int si,int ei) {
		if(si>=ei) {
			return;
		}
		int mid=(si+ei)/2;
		mergeSort(arr,si,mid);
		mergeSort(arr,mid+1,ei);
		mergeSort(arr,si,mid,ei);
	}
	public static void mergeSort(int []arr,int si,int mid ,int ei) {
			int temp[]=new int[ei-si+1];
			int i=si;
			int j=mid+1;
			int k=0;
			while(i<=mid && j<=ei) {
				if(arr[i]< arr[j]) {
					temp[k++]=arr[i++];
				}
				else {
					temp[k++]=arr[j++];
				}
			}
			while(j<=mid) {
				temp[k++]=arr[i++];
			}
			while(j<=ei) {
				temp[k++]=arr[j++];
			}
			for(k=0, i=si; k<temp.length; k++, i++) {
				arr[i]=temp[k];
			}
	}
	public static void main(String[] args) {
		int arr[]= {5,7,8,9,2,4,6};
		System.out.println("Original Array:");
		printArr(arr);
		mergeSort(arr, 0, arr.length-1);
		System.out.println("Sorted Array:");
		printArr(arr);
	}
}
