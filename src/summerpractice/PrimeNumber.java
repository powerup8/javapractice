package summerpractice;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		int count=0;
		System.out.print("Enter a number : ");
		Scanner input=new Scanner(System.in);
		int num=input.nextInt();
		if (num%1 ==0){
			count+=1;
			
		}
		else if(num%num==0) {
			count+=1;
		}
		if(count==2) {
			System.out.println(num+" "+"is a prime number");
			
		}
		else {
			System.out.println(num+"  "+"is not a prime number");
		}
		

	}

}
