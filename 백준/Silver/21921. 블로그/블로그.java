import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int X = Integer.parseInt(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		int[] arr = new int[N];
		
		for (int i = 0; i < N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		int slidingSum = 0;
		for (int i = 0; i < X; i++) {
			slidingSum += arr[i];
		}
		
		int ans = slidingSum;
		int idx = 0;
		int sameCnt = 1;
		
		for (int i = X; i < N; i++) {
			slidingSum -= arr[idx++];
			slidingSum += arr[i];
			
			if (ans < slidingSum) {
				ans = slidingSum;
				sameCnt = 1;
			} else {
				if (ans == slidingSum) {
					sameCnt++;
				}
 			}
		}
		
		if (ans == 0) {
			System.out.println("SAD");
		} else {
			System.out.println(ans);
			System.out.println(sameCnt);
		}
		
	}

}
