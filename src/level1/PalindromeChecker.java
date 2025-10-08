package level1;

import java.util.Scanner;

public class PalindromeChecker {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter any word or phrase: ");
        String str = input.nextLine();

        String cleaned = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                if (ch >= 'A' && ch <= 'Z') {
                    ch = (char)(ch + 32);
                }
                cleaned += ch;
            }
        }

        boolean isPalindrome = true;
        int len = cleaned.length();
        for (int i = 0; i < len / 2; i++) {
            if (cleaned.charAt(i) != cleaned.charAt(len - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("It's a Palindrome.");
        } else {
            System.out.println("Not a Palindrome.");
        }

        input.close();
    }
}
