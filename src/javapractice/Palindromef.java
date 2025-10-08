package javapractice;

public class Palindromef {

	public static void main(String[] args) {
		Palindromef.palindrome(1221);
		palindrome(327);
		palindrome(1991);
		palindrome(4444);
		palindrome(1446);
		
		

	}
	public static void palindrome(int num) {
		int temp=num;
		int r,sum=0;
		while(num>0) {
			r=num%10;
			sum=sum*10+r;
			num=num/10;
			
		}
		if(temp==sum) {
			System.out.println(temp+" "+"is a palimdrome");
		}
		else {
			System.out.println(temp+" "+"is not a palindrome");
		}
		
	}

}
