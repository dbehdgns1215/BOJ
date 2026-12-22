import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		String str = br.readLine();
		
		char[] line = new char[N];
		boolean[] ans = new boolean[N];
		int pCnt = 0;
		
		for (int i = 0; i < N; i++) {
			line[i] = str.charAt(i);
			if (line[i] == 'H') {
				ans[i] = true;
			} else {
				pCnt++;
			}
		}
		
		for (int i = 0; i < N; i++) {
			if (line[i] == 'H') {
				for (int j = i - K; j <= i + K; j++) {
					if (j < 0 || j >= N) continue;
					
					if (ans[j]) continue;
					
					if (line[j] == 'P') {
						ans[j] = true;
						break;
					}
				}
			}
		}
		
		int pAnsCnt = 0;
		
		for (int i = 0; i < N; i++) {
			if (line[i] == 'P' && ans[i]) {
				pAnsCnt++;
			}
		}
		
		System.out.println(pAnsCnt);
	}

}
