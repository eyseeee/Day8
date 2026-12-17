package Day8;

public class Fibonacci {
    public static void main(String[] args) {
    	int first=0;
    	int second = 1;
    	for(int i=0;i<10;i++) {
    		System.out.println(first+" ");
    		int temp = first;
    		first = second;
    		second = temp+second;
    	}
    }
}
