package javapractice;

public class Constructor {
    public int i;
	public static void main(String[] args) {
		Constructor c=new Constructor(89);
		System.out.println(c.i);
		
	}
	public Constructor() {
		i=20;
	}
	public Constructor(int a) {
		i=a;
	}

}
