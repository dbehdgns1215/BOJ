import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		// TODO Auto-generated method stub
		// 1  2  4  7  11
		//  1  2  3  4   5
		// 1  1  1  1
		// 0  1  3  6
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		StringBuilder sb = new StringBuilder();
		
		for (int i = 0; i < N; i++) {
//			int K = Integer.parseInt(br.readLine());
//			int maxPieces = 0;
//			
//			int pieces = 1;
//			int giveToYH = 0;
//			for (int j = 1; j <= K; j++) {
//				pieces += j;
//				giveToYH += j;
//				
//				if (giveToYH >= pieces) break;
//				maxPieces = Math.max(maxPieces, pieces - giveToYH);
//			}
//			
//			sb.append(maxPieces).append("\n");
			
			System.out.println(1);
		}
		
//		System.out.println(sb);
	}

}
