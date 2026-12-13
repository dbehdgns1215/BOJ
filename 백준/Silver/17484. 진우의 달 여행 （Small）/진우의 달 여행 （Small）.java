import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	public static int[] dr = {1, 1, 1};
	public static int[] dc = {-1, 0, 1};
	
	public static boolean[][] visited;
	public static int[][] arr;
	public static int N;
	public static int M;
	
	public static int minOil = Integer.MAX_VALUE;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		
		arr = new int[N + 2][M];
		visited = new boolean[N + 2][M];
		
		for (int i = 1; i <= N; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < M; j++) {
				arr[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
//		for (int i = 0; i < N + 2; i++) {
//			for (int j = 0; j < M; j++) {
//				System.out.print(arr[i][j] + " ");
//			}System.out.println("");
//		}
//		
		
		for (int i = 0; i < M; i++) {
//			visited[0][i] = true;
			bfs(0, i, 0, -1);
		}
		
		System.out.println(minOil);
	}

	private static void bfs(int r, int c, int oil, int prevDir) {
		
		if (r == N + 1) {
			if (minOil > oil) {
				minOil = oil;
			} else {
				return;
			}
		}
		
		for (int dir = 0; dir < 3; dir++) {
			if (prevDir == dir) continue;
			
			int nr = dr[dir] + r;
			int nc = dc[dir] + c;
			
			if (nr < 0 || nc < 0 || nr > N + 1 || nc >= M) continue;
			if (visited[nr][nc]) continue;
			
			visited[nr][nc] = true;
			
			bfs(nr, nc, (oil + arr[nr][nc]), dir);
			
			visited[nr][nc] = false;
		}
	}
}
