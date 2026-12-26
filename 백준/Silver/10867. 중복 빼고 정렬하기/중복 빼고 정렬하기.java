import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		boolean[] isUsed = new boolean[2001];
		
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		for (int i = 0; i < N; i++) {
			int cur = Integer.parseInt(st.nextToken());
			
			cur += 1000;
			
			if (isUsed[cur]) {
				continue;
			} else {
				isUsed[cur] = true;
				pq.offer(cur);
			}
		}
		
		StringBuilder sb = new StringBuilder();
		
		while(!pq.isEmpty()) { 
			int cur = pq.poll();
			
			cur -= 1000;
				
			sb.append(cur).append(" ");
		}
		
		System.out.println(sb);

	}

}
