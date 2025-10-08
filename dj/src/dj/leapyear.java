package dj;

import java.util.Scanner;
public class leapyear {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the year:");
		int year=sc.nextInt();
		if(year %4==0 || year%400==0 && year%100!=0 ) {
			System.out.println("the year is leapyear");
		}
		else {
			System.out.println("the year is not leapyear");
		}
			
	}
}
