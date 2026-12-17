package Day8;

public class evenOddRecur {
	static int count = 0;
    static void Even(int n) {
    	if(count<=n) {
    		System.out.print(count+" ");
    		count+=2;
    		Even(n);
    	}
    	return;
    }
    static int count2 = 1;
    static void Odd(int n) {
    	if(count2<=n) {
    		System.out.print(count2+" ");
    		count2+=2;
    		Odd(n);
    	}
    	
    	return;
    }
    static void EvenTop(int n) {
    	if(n%2!=0) n--;
    	if(n>=0) {
    		System.out.print(n+" ");
    		EvenTop(n-2);
    	}
    	
    	return;
    }
    static void OddTop(int n) {
    	if(n%2==0) n--;
    	if(n>=1) {
    		System.out.print(n+" ");
    		OddTop(n-2);
    	}
    	
    	return;
    }
    public static void main(String[] args) {
    	Even(6);
    	System.out.println();
    	Odd(6);
    	System.out.println();
    	EvenTop(6);
    	System.out.println();
    	OddTop(6);
    }
}
