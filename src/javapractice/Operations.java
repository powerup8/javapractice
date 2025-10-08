package javapractice;

public class Operations {

	public static void main(String[] args) {
		
		System.out.println("addition :"+Operations.add(20,30));
		
		System.out.println("subtraction:"+Operations.sub(10,5));
		
		System.out.println("multiplication:"+Operations.mul(12,45));
		
		System.out.println("division:"+Operations.div(500,10));

	}
	public static int add(int x,int y) {
		return x+y;
	}
	public static int sub(int a,int b) {
		return a-b;
	}
	public static int mul(int p,int q) {
		return p*q;
	}
	public static int div(int s,int t) {
		return s/t;
	}

}
