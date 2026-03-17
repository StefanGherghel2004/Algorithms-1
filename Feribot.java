
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

public class Feribot {

	static class Task {
		public static  final String INPUT_FILE = "feribot.in";
		public static final String OUTPUT_FILE = "feribot.out";

		int N;
		int K;
		long[] v;

		public void solve() {
			readInput();
			writeOutput(getResult());
		}

		private void readInput() {
			try {
				Scanner sc = new Scanner(new File(INPUT_FILE));
				N = sc.nextInt();
				K = sc.nextInt();

				v = new long[N + 1];
				for (int i = 1; i <= N; i++) {
					v[i] = sc.nextLong();
				}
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

			long max = - 1;
			long sum = 0;

			// determining the heaviest car and the sum of all weights
			for (int i = 1; i < N; i++) {
				if (v[i] > max) {
					max = v[i];
				}
				sum += v[i];
			}

			//  binary search between:
			long left = max;  // smallest possible value (heaviest car)
			long right = sum; // biggest value (the sum of all weights)

			long result = 0;
			while (left <= right) {
				long maxVal = left + (right - left) / 2;

				int ferrys = 1; // ferries used 
				long ferrySum = 0; // the weight carried by current ferry

				/* simple greedy logic we load the cars in order until 
				we achieve maxVal and then increase the number of ferries */
				for (int i = 1; i <= N; i++) {
					// one more ferry needed condition
					if (v[i] + ferrySum > maxVal) {
						ferrys++;
						ferrySum = 0;
					}

					ferrySum += v[i];
				}

				// we verify if we loaded at most K ferries and updating result 
				if (ferrys <= K) {
					right = maxVal - 1;
					result = maxVal;
				} else {
					left = maxVal + 1;
				}



			}

			return result;
		}



	}

	public static void main(String[] args) {
		new Task().solve();
	}
}
