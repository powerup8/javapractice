import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
    	
    	
        System.out.print("Enter a String:");
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        /* Enter your code here. Print output to STDOUT. */
        for(int i=0;i<A.length();i++){
            int j = A.length() - 1 - i; // mirror index
            if (A.charAt(i) != A.charAt(j)) {
                System.out.println("No");
                return; // stop if mismatch found
            }
        }
        System.out.println("Yes");
    }
}
