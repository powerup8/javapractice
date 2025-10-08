package strings;

public class Test {

	public static void main(String[] args) {
		String s1="pavani";
		String s2="pavanivayala592@gmail.com";
		String s3="PAVANI";
		System.out.println(s1);
		System.out.println(s2); 
		String s4=new String("pavani");
		System.out.println(s3);
		System.out.println(s1==s3);//address verifies
		System.out.println(s1=s3);
		System.out.println(s1.equals(s3));//data verifies
		//String methods
		 //startsWith endsWith contains equals equalsIgnoreCase
		System.out.println(s1.equalsIgnoreCase(s3));
		System.out.println(s1.contains("i"));
		System.out.println(s1.startsWith("pa"));
		System.out.println(s1.endsWith("a"));
		System.out.println(s1.toUpperCase());
		System.out.println(s3.toLowerCase());
		System.out.println(s1.length());
		System.out.println(s2.length());
		System.out.println(s3.length());
		System.out.println(s1.toCharArray());
		System.out.println(s2.toCharArray());
		System.out.println(s3.toCharArray());
		System.out.println(s2.indexOf("i"));
		System.out.println(s1.indexOf("r"));
		System.out.println(s1.lastIndexOf("n"));
		System.out.println(s1.indexOf("a"));
		System.out.println(s1.substring(2,4));
	}

}
