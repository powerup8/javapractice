package summerpractice;

public class FizzBuzz {

	public static void main(String[] args) {
		System.out.println("Number between 1 to 100:");
		int three=3,five=5;
		int limit1=30,limit2=50;
		for(int i=1;i<=100;i++) {
			if(i%15==0) {
				System.out.println("FizzBuzz");
			}
			
			if(i%3==0) {
				System.out.println("Fizz");
				
			}
			else if(i%5==0) {
				System.out.println("Buzz");
			}
			else {
				System.out.println(i);
			}
		}

	}

}
