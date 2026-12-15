import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	public static class Pair {
		int r, c;
		int brokenCnt = 0;
		public Pair(int r, int c, int brokenCnt) {
			this.r = r; this.c = c; this.brokenCnt = brokenCnt;
		}
	}
	
	public static int[] dr = {-1, 0, 1, 0};
	public static int[] dc = {0, 1, 0, -1};

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		int[][] map = new int[N][M];
		
		for (int i = 0; i < N; i++) {
			String line = br.readLine();
			for (int j = 0; j < M; j++) {
				map[i][j] = line.charAt(j) - '0';
			}
		}
		
		Queue<Pair> q = new ArrayDeque<>();
		
		int[][][] dist = new int[N][M][K + 1];
		dist[0][0][0] = 1;
		q.offer(new Pair(0, 0, 0));
		
		while (!q.isEmpty()) {
		    Pair cur = q.poll();
		    int curDist = dist[cur.r][cur.c][cur.brokenCnt];

		    if (cur.r == N - 1 && cur.c == M - 1) {
		        System.out.println(curDist);
		        return;
		    }

		    for (int dir = 0; dir < 4; dir++) {
		        int nr = cur.r + dr[dir];
		        int nc = cur.c + dc[dir];

		        if (nr < 0 || nc < 0 || nr >= N || nc >= M) continue;

		        if (map[nr][nc] == 0) {
		            int brokenCnt = cur.brokenCnt;

		            if (dist[nr][nc][brokenCnt] == 0) {
		                dist[nr][nc][brokenCnt] = curDist + 1;
		                q.offer(new Pair(nr, nc, brokenCnt));
		            }
		        } else {
		            if (cur.brokenCnt < K && dist[nr][nc][cur.brokenCnt + 1] == 0) {
		            	int brokenCnt = cur.brokenCnt + 1;
		                dist[nr][nc][brokenCnt] = curDist + 1;
		                q.offer(new Pair(nr, nc, brokenCnt));
		            }
		        }
		    }
		}

		System.out.println(-1);
	}

}
