package Day8;

public class RevRec {
	static int reverse(int x, int n) {
		if(x>0) {
			n = n*10 + x%10;
			return reverse(x/10,n);
		}
		return n;
	}
    public static void main(String[] args) {
    	int ans = reverse(4242,0);
    	System.out.println(ans);
    }
}
