package Day8;
import java.util.*;
public class factorial {
    static int product = 1;
    static int factorialcalc(int x) {
    	if(x>=1) {
    		product *= x;
    		factorialcalc(x-1);
    	}
    	return product;
    }
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter the Integer:");
    	int num = sc.nextInt();
    	System.out.println(factorialcalc(num));
    	sc.close();
    }
}
