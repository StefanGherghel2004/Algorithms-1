import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Badgpt {

	static class Task {
		public static  final String INPUT_FILE = "badgpt.in";
		public static final String OUTPUT_FILE = "badgpt.out";
		public static final int MOD = 1000000007;
		public static final int[][] FIBOMAT = {{1,1}, {1, 0}};
		
		String line;
		public void solve() {
			readInput();
			writeOutput(getResult());
		}

		private void readInput() {
			try {
				Scanner sc = new Scanner(new File(INPUT_FILE));
				line = sc.nextLine();

				sc.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		private void writeOutput(long result) {
			try {
				PrintWriter pw = new PrintWriter(new File(OUTPUT_FILE));
				pw.printf("%d\n", result);
				pw.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		private long getResult() {

			/* pattern match to take combinations like n5 or u7
			the only letters we are interested in are u and n */
			Pattern pattern = Pattern.compile("([nu])(\\d+)");
			Matcher matcher = pattern.matcher(line);

			long result = 1;
			while (matcher.find()) {
				/* we take just the number meaning the number of
				occurrences of the letter (n or u) */
				long number = Long.parseLong(matcher.group(2));

				int[][] mat = powMatrix(FIBOMAT, number);
				result *= mat[0][0];
				result = result % MOD;

			}

			return result;
		}


		public int[][] powMatrix(int[][] matrix, long n) {

			// base case returning the matrix itself
			if (n == 1) {
				return matrix;
			}

			// declarations to avoid duplicate recursive calls
			int[][] halfPowMat = powMatrix(matrix, n / 2);
			int[][] mulHalfPow = matMul(halfPowMat, halfPowMat);

			// x ^ even = x ^ (even / 2) * x ^ (even / 2)
			if (n % 2 == 0) {
				return mulHalfPow;
			}

			// x ^ odd = x ^ (odd / 2) * x ^ (odd / 2) * x
			return matMul(mulHalfPow, matrix);
		}

		public int[][] matMul(int[][] a, int[][] b) {
			int[][] result = new int[2][2];

			// multiplication of 2x2 matrices
			result[0][0] = (int) (((long) a[0][0] * b[0][0] + (long) a[0][1] * b[1][0]) % MOD);
			result[0][1] = (int) (((long) a[0][0] * b[0][1] + (long) a[0][1] * b[1][1]) % MOD);
			result[1][0] = (int) (((long) a[1][0] * b[0][0] + (long) a[1][1] * b[1][0]) % MOD);
			result[1][1] = (int) (((long) a[1][0] * b[0][1] + (long) a[1][1] * b[1][1]) % MOD);
			
			return result;
		}


	}

	public static void main(String[] args) {
		new Task().solve();
	}
}
