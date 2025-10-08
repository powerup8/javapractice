package javapractice;

import java.util.Scanner;

public class Primenumber {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.print("enter n value:");
		int n=scanner.nextInt();
		int count=0;
		int i;
		if(n>1) {
			for(i=1;i<=n/2;i++) {
				if(n%i==0) {
					count++;
				}
				
			}
			if(count==2) {
				System.out.println(n+" "+"is a primenumber");
			}
			else {
				System.out.println(n +" "+"not a prime number");
			}
			
		}
		else {
			System.out.println();
		}
		
		
		
		
				
	}
	

}


