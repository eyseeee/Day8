package Day8;

public class ThreeFibo {
	 public static boolean threeFibonacciSum(int n) {
	        long a=0,b=1,c=1;
	        while(a+b+c<n){
	            a = b;
	            b = c;
	            c = a+b;
	        }
	        return a+b+c==n;
	 }
	 public static void main(String[] args) {
		 System.out.println(threeFibonacciSum(9));
		 System.out.println(threeFibonacciSum(16));
	 }
}
