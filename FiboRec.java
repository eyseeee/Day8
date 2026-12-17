package Day8;

public class FiboRec {
	 public static int fib(int n) {
	        if(n<=1){
	            return n;
	        }
	        else{
	            return fib(n-1) + fib(n-2);
	        }
	 }
	 public static void main(String[] args) {
		 int sum = fib(6);
		 System.out.println(sum);
	 }
}
