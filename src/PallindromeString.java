import java.util.Scanner;

public class PallindromeString {

	public static void main(String[] args) {
		// 2. Implement a program to check if a string is a palindrome.
		System.out.println("Enter String : ");
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		boolean b = pallindrome(str);
		if(b==true)
			System.out.println("given strin is pallindrome string");
		else
			System.out.println("Not Pallindrome");
	}
//string : aabaabaa 01234567
	public static boolean pallindrome(String str) {
		
		char c[] = str.toCharArray();
		for(int i=0;i<=str.length()/2;i++) {
			if(c[i]==c[str.length()-i-1]) {
				continue;
			}
			else {
				return false;
			}
		}
		return true;	 
	}
}
