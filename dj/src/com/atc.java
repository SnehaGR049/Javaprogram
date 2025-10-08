package com;

import java.util.Scanner;

public class atc {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("age:");
		int age=sc.nextInt();
		String name=sc.next();
		System.out.println(name);
		if(age>18)
		{
			System.out.println("is an adult");
		}
		else if(age<=18 && age>10)
		{
			System.out.println("is an teenager");
		}
		else
		{
			System.out.println("is an child");
		}
	}
}
