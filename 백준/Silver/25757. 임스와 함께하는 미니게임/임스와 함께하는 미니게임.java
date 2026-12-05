import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int n = Integer.parseInt(st.nextToken());
		
		String gameType = st.nextToken();
		
		HashMap<String, Integer> player = new HashMap<>();
		
		int maxPlayer = 0;
		
		if (gameType.equals("Y")) {
			maxPlayer = 2;
		} else if (gameType.equals("F")) {
			maxPlayer = 3;
		} else {
			maxPlayer = 4;
		}
		
		int currentPlayer = 1;
		
		int ans = 0;
		
		for (int i = 0; i < n; i++) {
			String name = br.readLine();
			
			if (player.containsKey(name)) {
				continue;
			} else {
				player.put(name, 1);
//				System.out.println(i + " " + name + "   "  + gameType);
				currentPlayer++;
			}
			
			if (currentPlayer == maxPlayer) {
				ans++;
				currentPlayer = 1;
			}

		}
		
		
		System.out.println(ans);
		
		
	}
}
