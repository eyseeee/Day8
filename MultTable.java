package Day8;

public class MultTable {
	static int counter = 1;
    static void Mult(int n) {
    	if(counter<=10) {
    		System.out.print(counter+"x"+n+"=");
    		System.out.print(counter*n);
    		System.out.println();
    		counter++;
    		Mult(n);
    	}
    	return;
    }
    public static void main(String[] args) {
    	Mult(10);
    }
}
