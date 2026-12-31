import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		StringBuilder sb = new StringBuilder();
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		HashSet<String> hs = new HashSet<>();
		
		for (int i = 0; i < N; i++) {
			String str = br.readLine();
			
			hs.add(str);
		}
		
		for (int i = 0; i < M; i++) {
			StringTokenizer cur = new StringTokenizer(br.readLine(), ",");
			
			while (cur.hasMoreTokens()) {
				String keyword = cur.nextToken();
				
				if (hs.contains(keyword)) {
					hs.remove(keyword);
				}
			}
			
			sb.append(hs.size()).append("\n");
		}
		
		System.out.println(sb);
	}

}
