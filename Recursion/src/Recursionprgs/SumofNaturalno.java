package Recursionprgs;

public class SumofNaturalno {
	public static int sum(int n) {
		if(n==1) {
			return 1;
		}
		return n + sum(n-1);
	
	}
	public static void main(String[] args) {
		int n=5;
		int result=sum(n);
		System.out.println("sum of first "+ n +" natural no is "+result);
	}
}
