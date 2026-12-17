package Day8;

public class Palindrome {
	static int reverse(int x, int n) {
		if(x>0) {
			n = n*10 + x%10;
			return reverse(x/10,n);
		}
		return n;
	}
	static boolean palindrome(int x) {
		int rev = reverse(x,0);
		return rev==x;
	}
    public static void main(String[] args) {
    	boolean res = palindrome(13231);
    	System.out.println(res);
    }
}
