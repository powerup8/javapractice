package javapractice;

import java.util.Scanner;

public class Sum {

	public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter a number:");
        int num=scanner.nextInt();
        int sum=0,r;
        while(num>0) {
        	r=num%10;
        	sum=sum+r;
        	num=num/10;
        }
        System.out.println(sum);
	}

}
