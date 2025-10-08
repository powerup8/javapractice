package summerpractice;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		String reverse="";
		Scanner input = new Scanner(System.in);
		System.out.print("Enter an String :");
		String str=input.next();
			for(int j=str.length()-1;j>=0;j--) {
				reverse+=str.charAt(j);
				
			}
			System.out.print(reverse);
	}

}
