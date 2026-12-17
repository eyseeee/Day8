package Day8;

public class PrimePalindrome {
	static boolean isPrime(int x,int n) {
		if(x<2) return false;
		if(n>x/n) return true;
		if(x%n==0) return false; 
		return isPrime(x,n+1);
	}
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
	static boolean primePalindrome(int x) {
		boolean a = palindrome(x);
		boolean b = isPrime(x,2);
		//System.out.println(a+" "+b);
		return a&b;
	}
    public static void main(String[] args) {
    	boolean res = primePalindrome(141);
    	System.out.println(res);
    }
}
