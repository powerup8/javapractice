package javapractice;

import java.util.Scanner;

public class Conditional {

	public static void main(String[] args) { 
		Scanner scanner=new Scanner(System.in);
		System.out.print("enter first number:");
		int num1=scanner.nextInt();
		System.out.print("enter second number:");
		int num2=scanner.nextInt();
		System.out.print("enter third number");
		int num3=scanner.nextInt();
		if(num1>num2) {
			if(num1>num3) {
				System.out.println("biggest of three is:"+num1);
				
			}
		}
		else if(num2>num3) {
				System.out.println("biggest of three is:"+num2);
				
		}
		else {
			System.out.println("biggest of three is:"+num3);
			
		}
		
	}
}   
