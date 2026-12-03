public class SumCalculator {
    static int sum(int n) {
    	// Base case: when n is the last number 1
        if (n == 1) return 1;
        // Recursive step: add the current sum and call itself
        return n + sum(n-1); 
    }
    public static void main(String[] args) {
    	// start the recursive call
        System.out.println(sum(5)); 
    }
}