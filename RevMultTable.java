package Day8;

public class RevMultTable {
    static void RevMult(int x,int n) {
    	if(n>=1) {
    		System.out.print(x+"x"+n+"=");
    		System.out.println(x*n);
    		RevMult(x,n-1);
    	}
    	return;
    }
    public static void main(String[] args) {
    	RevMult(10,10);
    }
}
