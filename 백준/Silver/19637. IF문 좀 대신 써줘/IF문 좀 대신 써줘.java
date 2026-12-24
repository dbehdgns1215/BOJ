import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		StringBuilder sb = new StringBuilder();

		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());

		int[] power = new int[N];
		String[] tag = new String[N];
		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			
			tag[i] = st.nextToken();
			power[i] = Integer.parseInt(st.nextToken());
		}
		
		for (int i = 0; i < M; i++) {
			int cur = Integer.parseInt(br.readLine());
			
//			for (int j = 0; j < N; j++) {
//				if (cur <= power[j]) {
//					sb.append(tag[j]).append("\n");
//					break;
//				}
//			}
			
			int left = 0;
			int right = N - 1;
			int ans = 0;

			while (left <= right) {
			    int mid = left + (right - left) / 2;

			    if (cur <= power[mid]) {
			        ans = mid;
			        right = mid - 1;
			    } else {
			        left = mid + 1;
			    }
			}
			sb.append(tag[ans]).append("\n");

		}
		System.out.println(sb);
	}

}
