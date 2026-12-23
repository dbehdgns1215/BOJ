import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int[] rank = new int[N + 1];
		
		for (int i = 1; i <= N; i++) {
			int cur = Integer.parseInt(st.nextToken());
			
			int skip = 0;
			
			stop:
			for (int j = 1; j <= N; j++) {
				
				if (skip == cur) {
					if (rank[j] != 0) {
						for (int k = j; k <= N; k++) {
							if (rank[k] == 0) {
								rank[k] = i;
								break stop;
							}
						}
					}
					rank[j] = i;
					break;
				}
				
				if (rank[j] == 0) {
					skip++;
					continue;
				} else if (rank[j] < i) continue;
				else if (rank[j] > i) skip++;
			}
		}
		
		StringBuilder sb = new StringBuilder();
		
		for (int i = 1; i <= N; i++) {
			if (i == N) {
				sb.append(rank[i]);
				break;
			}
			sb.append(rank[i]).append(" ");
		}
		
		System.out.println(sb);
	}

}