package javapractice;

public class First {
	
	int sum(int a, int b) {
		return a+b;
	}
	double sum(int a, double b) {
		return a+b;
	}
	

	public static void main(String[] args) {
		int a =20,b=30;
		int c=a+b;
		int d=b-a;
		int e=a*b;
		int f=b/a;
		System.out.println("sum of a and b is:"+c);
		System.out.println("sub of a and b:"+d);
		System.out.println("mul of a and b:"+e);
		System.out.println("div of a and b:"+f);
		First s=new First();
		System.out.println(s.sum(1, 2));
		System.out.println(s.sum(2, 0.7));
		
	  

	}

}
