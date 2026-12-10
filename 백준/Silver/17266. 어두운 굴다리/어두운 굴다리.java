import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		int M = Integer.parseInt(br.readLine());
		
		int dist = Integer.MIN_VALUE;

		int[] place = new int[M + 1];
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		for (int i = 1; i <= M; i++) {
			int a = Integer.parseInt(st.nextToken());
			place[i] = a;
		}
		
		for (int i = 2; i <= M; i++) {
			int space = (int) Math.ceil((place[i] - place[i - 1]) / 2.0);
			dist = Math.max(dist, space);
		}
		
		dist = Math.max(dist, place[1]);
		dist = Math.max(dist, N - place[M]);
		
		System.out.println(dist);
	}
//	0 1.. 2 3 4 5 6 7 8.. 9 10
}
