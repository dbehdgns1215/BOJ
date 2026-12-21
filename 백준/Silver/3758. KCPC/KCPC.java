import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	public static class Team implements Comparable<Team> {
		int tId;
		int totalScore;
		int submitCnt;
		int lastSubmitDate;
		
		public Team(int tId, int totalScore, int submitCnt, int lastSubitDate) {
			this.tId = tId;
			this.totalScore = totalScore;
			this.submitCnt = submitCnt;
			this.lastSubmitDate = lastSubitDate;
		}
		
		@Override
		public int compareTo(Team o) {
			if (this.totalScore != o.totalScore) {
				return Integer.compare(o.totalScore, this.totalScore);
			}
			
			if (this.submitCnt != o.submitCnt) {
				return Integer.compare(this.submitCnt, o.submitCnt);
			}
			
			return Integer.compare(this.lastSubmitDate, o.lastSubmitDate);
		}
		
	}
	
	public static class Problem {
		int tId;
		int maxScore;
		
		public Problem(int tId, int maxScore) {
			this.tId = tId;
			this.maxScore = maxScore;
		}
	}

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		
		int T = Integer.parseInt(br.readLine());
		
		for (int test_case = 0; test_case < T; test_case++) {
			
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			int n = Integer.parseInt(st.nextToken());
			int k = Integer.parseInt(st.nextToken());
			int t = Integer.parseInt(st.nextToken());
			int m = Integer.parseInt(st.nextToken());
			
			PriorityQueue<Team> pq = new PriorityQueue<>();
			
			Team[] teams = new Team[n + 1];
			Problem[][] problems = new Problem[k + 1][n + 1];
			
			for (int i = 1; i <= k; i++) {
				for (int j = 1; j <= n; j++) {
					problems[i][j] = new Problem(j, 0);
				}
			}
			
			for (int i = 1; i <= n; i++) {			
				teams[i] = new Team(i, 0, 0, 0);
			}
			
			for (int i = 0; i < m; i++) {
				st = new StringTokenizer(br.readLine());
				
				int tId = Integer.parseInt(st.nextToken());
				int pId = Integer.parseInt(st.nextToken());
				int score = Integer.parseInt(st.nextToken());
				
				teams[tId].submitCnt++;
				teams[tId].lastSubmitDate = i;
				
				if (problems[pId][tId].maxScore < score) {
					problems[pId][tId].maxScore = score;
				}
			}
			
			for (int i = 1; i <= k; i++) {
				for (int j = 1; j <= n; j++) {
					if (problems[i][j].maxScore == 0) continue;
					
					teams[j].totalScore += problems[i][j].maxScore;
				}
			}
			
			for (int i = 1; i <= n; i++) {
				pq.offer(new Team(i, teams[i].totalScore, teams[i].submitCnt, teams[i].lastSubmitDate));
			}
			
			int rank = 1;
			while (true) {
				Team cur = pq.poll();
				if (cur.tId == t) {
					sb.append(rank).append("\n");
					break;
				} else {
					rank++;
				}
			}
		}
		
		System.out.print(sb);
	}

}
