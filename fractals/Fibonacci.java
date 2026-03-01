package fractals;
public class Fibonacci {
	public double[][] getFibSeq(int len) {
		double[][] results =new double[len][len];
		double fib;

		for (int i = 0; i < len; i++) {
			fib=fibDbl(i);
			results[0][i]=fib;
			results[1][i]=i;
		}
		return results;
	}
	static double fibDbl(int n) {
		if (n <= 1) return n; 
		return fibDbl(n-1) + fibDbl(n-2); 
	}
}
