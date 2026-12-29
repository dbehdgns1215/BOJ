import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		// 최대 글자 10글자 -> 알파벳 배열 26번 탐색 -> 최대 100개 -> 그냥 바로 완탐
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		int[][] arr = new int[N][27];
		
		Queue<Integer> q = new ArrayDeque<>();
		
		String std = br.readLine();
		
		for (int j = 0; j < std.length(); j++) {
			int cur = std.charAt(j) - 'A';
			arr[0][cur]++;
			q.offer(cur);
		}
		
		for (int i = 1; i < N; i++) {
			String str = br.readLine();
			
			for (int j = 0; j < str.length(); j++) {
				int cur = str.charAt(j) - 'A';
				arr[i][cur]++;
			}
		}
		
		int ans = 0;
		
		int size = q.size();
		
		for (int k = 1; k < N; k++) {
			int aCnt = 0;
			int bCnt = 0;
			
			for (int i = 0; i < size; i++) {
				int cur = q.poll();

				if (arr[k][cur] > 0) {
					arr[k][cur]--;
					aCnt++;
				}
				
				q.offer(cur);
			}
			
			for (int i = 0; i < 27; i++) {
				if (arr[k][i] > 0) {
					while (arr[k][i] > 0) {
						arr[k][i]--;
						bCnt++;
					}
				}
			}

			if (size - aCnt <= 1 && bCnt <= 1) {
			    ans++;
			}
		}
		
		System.out.println(ans);

	}

}
