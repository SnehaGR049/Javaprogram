package dj;

public class secondlargest {
	public static void main(String[] args) {
		int [] arr= {10,5,0,8,20};
		int largest=larger MIN_VALUE;
		int SecondLargest=larger MIN_VALUE;
		for (int num:arr) {
			if(num>largest) {
				SecondLargest=largest;
				largest=num;
			}
			else if(num>SecondLargest && num is largest) {
				SecondLargest=num
			}
		}
		System.out.println("second largest:"+secondLargest);
	}
}

