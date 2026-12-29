import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		// 최대 글자 10글자 -> 알파벳 배열 26번 탐색 -> 최대 100개 -> 그냥 바로 완탐
		// 왜 해설을 하냐? -> 실버 2 주제에 정답 비율 28%인게 마음에 안듦 -> 이거 보고 도움이 되길
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		int[][] alphabets = new int[N][27];
		
		Queue<Integer> q = new ArrayDeque<>(); // 그 마저도 알파벳 배열 탐색 줄이려고 도입
		
		String std = br.readLine();
		
		// 첫 단어 저장
		for (int j = 0; j < std.length(); j++) {
			int cur = std.charAt(j) - 'A';
			alphabets[0][cur]++;
			q.offer(cur);
			// 첫 단어 해부해서 알파벳 배열에 슛
		}
		
		// 2번째 단어부터 N번째 단어까지
		for (int i = 1; i < N; i++) {
			String str = br.readLine();
			
			for (int j = 0; j < str.length(); j++) {
				int cur = str.charAt(j) - 'A';
				alphabets[i][cur]++; // 해부해서 슛
			}
		}
		
		int ans = 0; // 첫 단어와 비슷한 단어 개수
		
		int size = q.size(); // 첫 단어 글자 수 만큼만 탐색하기 위해
		
		for (int k = 1; k < N; k++) {
			int aCnt = 0; // 첫 단어와 i번째 단어의 개별 글자가 동일한 횟수
			int bCnt = 0; // 첫 단어와 i번째 단어의 개별 글자가 동일하지 않은 횟수
			
			for (int i = 0; i < size; i++) {
				int cur = q.poll();

				// K번째 단어랑 첫 번째 단어 하나씩 비교해가며 동일한 개수 카운트
				if (alphabets[k][cur] > 0) {
					alphabets[k][cur]--;
					aCnt++;
				}
				
				q.offer(cur);
			}
			
			// 이제 한 글자 추가, 삭제, 변경의 경우를 검사하기 위해서 다른 횟수 카운트
			for (int i = 0; i < 27; i++) {
				if (alphabets[k][i] > 0) {
					while (alphabets[k][i] > 0) {
						// 만약 a[k][i] > 2 이면, AA 처럼 2번 나온 거니까 while문 도입
						alphabets[k][i]--;
						bCnt++;
					}
				}
			}

			// 결과적으로,
			// 글자 수 모두 동일(size - aCnt == 0 && bCnt == 0)
			// 글자 수 하나만 틀리고 모두 맞음(size - aCnt == 1 && bCnt == 1)
			if (size - aCnt <= 1 && bCnt <= 1) {
			    ans++;
			}
		}
		
		System.out.println(ans);
	}
}
