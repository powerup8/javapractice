package staticOrnonstatic;

public class Test2 {

	public static void main(String[] args) {
		//Test1.main(args);
		//System.out.println(Test1.number);
		//Test1.print();
		//Test1 t=new Test1();
		//t.print2();
		System.out.println("main method");
	}
		static {
			System.out.println("static block");
		}
		{
			System.out.println("non static block");
		}
		public Test2() {
			System.out.println("Constructor");
			
		}
		//static
		//mainmethod
		//non static
		//constructor

}
