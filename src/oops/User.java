package oops;

public class User {

	public static void main(String[] args) {
		 Guest g=new Guest();
		 g.read();
		 System.out.println("Guest code:");
		 Developer d=new Developer();
		 d.read();
		 d.write();
		 System.out.println("Developer code:");
		 Admin a=new Admin();
		 a.read();
		 a.write();
		 a.manage();
		 System.out.println("Admin code:");
	}

}
