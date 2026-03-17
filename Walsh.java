
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

// class used for representing a position in the Walsh matrix
class Pair {
	int x;
	int y;

	public Pair(int x, int y) {
		this.x = x;
		this.y = y;
	}


}
public class Walsh {

	static class Task {
		public static final String INPUT_FILE = "walsh.in";
		public static final String OUTPUT_FILE = "walsh.out";
		int N;
		int K;
		Pair[] indices;

		public void solve() {
			readInput();
			writeOutput(getResult());
		}

		private void readInput() {
			try {
				Scanner sc = new Scanner(new File(INPUT_FILE));
				N = sc.nextInt();
				K = sc.nextInt();

				indices = new Pair[K + 1];

				for (int i = 1; i <= K; i++) {
					indices[i] = new Pair(sc.nextInt(), sc.nextInt());
				}

				sc.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		private void writeOutput(int[] result) {
			try {
				PrintWriter pw = new PrintWriter(new File(OUTPUT_FILE));
				for (int i = 1; i <= K; i++) {
					pw.println(result[i]);
				}
				pw.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		private int[] getResult() {

			int[] result = new int[K + 1];

			for (int i = 1; i <= K; i++) {
				result[i] = calculateResult(indices[i].x, indices[i].y, N);
			}

			return result;
		}

		/* recursive function to determine value at position (x, y) in a Walsh
		matrix of size N */
		public static int calculateResult(int x, int y, int N) {
			// Walsh (1x1) = {0}
			if (N == 1) {
				return 0;
			}

			// bottom right quadrant => negating the value of the recursive call
			if (x > N / 2 && y > N / 2) {
				return  not(calculateResult(relativePos(x, N), relativePos(y, N), N / 2));
			}

			return calculateResult(relativePos(x, N), relativePos(y, N), N / 2);

		}

		// negation function
		public static int not(int x) {
			if (x == 1) {
				return 0;
			}

			return 1;
		}

		// maping coordinate value in NxN matrix to local one in N / 2 x N / 2 
		public static int relativePos(int x, int N) {

			/* this includes cases where the position is on the last row/column
			or in the middle ones (needed because we work with index from 1) */
			if (x % (N / 2) == 0) {
				return N / 2;
			}
			
			return x % (N / 2);
		}

	}

	public static void main(String[] args) {
		new Task().solve();
	}
}
