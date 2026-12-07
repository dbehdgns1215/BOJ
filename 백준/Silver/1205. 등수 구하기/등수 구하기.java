import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken()); // 초기 랭킹 리스트 정보 개수
		int tsScore = Integer.parseInt(st.nextToken()); // 태수의 점수
		int P = Integer.parseInt(st.nextToken()); // 랭킹 리스트 상한
		
		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
		
		if (N != 0) {
			st = new StringTokenizer(br.readLine());			
		}
		for (int i = 0; i < N; i++) {
			int score = Integer.parseInt(st.nextToken());
			pq.offer(score);
		}
		
		int rank = 1;
		int rankSkip = 0;
		
		int minScore = Integer.MAX_VALUE;
		int prevScore = 0;
		
		for (int i = 0; i < N; i++) {
			if (pq.isEmpty()) continue;
			int curScore = pq.poll();
			minScore = curScore;
			
			if (curScore < tsScore) break;
			
			if (curScore > tsScore) {
				if (prevScore == curScore) continue;
				rank = rank + 1 + rankSkip;
				rankSkip = 0;
			}
			else if (curScore == tsScore) {
				rankSkip++;
				prevScore = curScore;
			}
		}
		
		if (N >= P && tsScore <= minScore) {
		    rank = -1;
		}
		
		if (rank == 1 && N == 0) {
			rank = 1;
		}
		
		System.out.println(rank);
	}

}
