package javapractice;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.print("enter a number:");
		int num=scanner.nextInt();
		int temp=num;
		int sum=0;
		int r;
		while(num>0) {
			r=num%10;
			sum=sum*10+r;
			num=num/10;
		}	
        if(temp==sum) {
        	System.out.println(temp+" "+"is a palindrome");
        }
        else {
        	System.out.println(temp+" "+"is not a palindrome");
        }
		

	}
}
