package Searching;

public class Largestinarray {
	public static int getlargest(int arr[]) {
		int largest= Integer.MIN_VALUE; //0
		int smallest= Integer.MAX_VALUE;//235687915
		for(int i=0; i<arr.length; i++) {
			if(largest<arr[i])
			{//0<1
				//1
				largest=arr[i];
			}
			if(smallest>arr[i])
			{//23548516 >1
				smallest=arr[i];
			}
		}
		System.out.println("the smallest element is:"+smallest);
		return largest;
	}
	public static void main(String[] args) {
		int[] arr= {1,4,7,8,3,9};
		int largest=getlargest(arr);
		System.out.println("the largest element is:"+largest);
		
	}

}
