import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		boolean[] switchh = new boolean[N + 1];
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		for (int i = 1; i <= N; i++) {
			if (Integer.parseInt(st.nextToken()) == 0) {
				switchh[i] = false;
			} else {
				switchh[i] = true;
			}
		}
		
		int J = Integer.parseInt(br.readLine());
		
		for (int i = 1; i <= J; i++) {
			st = new StringTokenizer(br.readLine());
			
			int gender = Integer.parseInt(st.nextToken());
			if (gender == 1) {
				// 남
				int num = Integer.parseInt(st.nextToken());

				int gop = 1;
				for (int j = num; j <= N; j = num * gop) {
					switchh[j] = !switchh[j];
					gop++;
				}
			} else {
				// 여
				int num = Integer.parseInt(st.nextToken());
				
				switchh[num] = !switchh[num];
				// 좌로굴러
				int right = 1;
				boolean early = false;
				for (int l = num - 1; l >= 1; l--) {
					if (num + right <= N) {
						if (switchh[l] == switchh[num + right]) {
							switchh[l] = !switchh[l];
							switchh[num + right] = !switchh[num + right];
							right++;
						} else {
							early = true;
							break;
						}
					} else {
						early = true;
						break;
					}
					
					if (early) break;
				}
			}
			
//			System.out.print("\ni = " + i + " :::: ");
//			for (int a = 1; a <= N; a++) {
//				if (switchh[a]) System.out.print(1 + " ");
//				else System.out.print(0 + " ");
//			}

		}
		
//		System.out.println("");
		StringBuilder sb = new StringBuilder();
		
		for (int i = 1; i <= N; i++) {
			if (switchh[i]) sb.append("1");
			else sb.append("0");
			if (i != N) sb.append(" ");
			if (i % 20 == 0) sb.append("\n");  // 이딴 기믹을 넣다니
		}
		
		System.out.println(sb);
	}

}
