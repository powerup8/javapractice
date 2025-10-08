package javapractice;

public class Methods {
	static int currentbalance=1000;

	public static void main(String[] args) {
		//block of code-method
		//syntax for writing a method
		//accessmodifier staticor nonstatic returntype method name(parameters) throws exceptionlist
		//{method body
		//returnv
		greetCustomer();
		Methods bank=new Methods();
		bank.deposit(200);
		bank.withdrawal(2000);
		bank.getcurrentbalance();
		System.out.println("current balance"+bank.getcurrentbalance());
		
		
		
	}
    public static void greetCustomer() {
    	System.out.println("hello welcome to banking system");
    }
    public void deposit(int amount) {
    	currentbalance+=amount;
    	System.out.println("deposited amount:"+amount);
    	System.out.println("current balance:"+currentbalance);
    	
    }
    public void withdrawal(int amount) {
    	currentbalance-=amount;
    	if(amount>currentbalance) {
    		System.out.println("The Amou nt should be less than  or equal to Current balance");
    	}
    	else {
    		System.out.println("current balance:"+ currentbalance);
    	}
    	
    	
    }
    public int getcurrentbalance() {
    	return currentbalance;
    }
    
}
