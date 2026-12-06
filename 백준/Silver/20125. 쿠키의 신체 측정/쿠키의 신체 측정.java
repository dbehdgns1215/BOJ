import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static class Pair {
		int x; int y;
		public Pair(int x, int y) {
			this.x = x; this.y = y;
		}
	}

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		char[][] arr = new char[N][N];
		
		for (int i = 0; i < N; i++) {
			String str = br.readLine();
			
			for (int j = 0; j < N; j++) {
				arr[i][j] = str.charAt(j);
			}
		}
		
		Pair head = null;
		Pair heart = null;
		int leftArm = 0;
		int rightArm = 0;
		int waist = 0;
		int leftLeg = 0;
		int rightLeg = 0;
		
		boolean findHead = false;
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < N; j++) {
				if (!findHead && arr[i][j] == '*') {
					findHead = true;
					head = new Pair(j, i);
					heart = new Pair(j, i + 1);
					break;
				}
			}
			
			if (head == null || i == head.y) continue;
			
			// 왼팔
			if (findHead && i == heart.y) {
				for (int j = 0; j < heart.x; j++) {
					if (arr[i][j] == '*') {
						leftArm++;
					} else if (leftArm != 0 && arr[i][j] != '*'){
						break;
					}
				}
			}
			
			// 오른팔
			if (findHead && i == heart.y) {
				for (int j = heart.x + 1; j < N; j++) {
					if (arr[i][j] == '*') {
						rightArm++;
					} else if (rightArm != 0 && arr[i][j] != '*'){
						break;
					}
				}
			}
			
			// 허리
			if (findHead && i == heart.y) {
				for (int k = i + 1; k < N; k++) {
					if (arr[k][heart.x] == '*') {
						waist++;
					} else if(waist != 0 && arr[k][heart.x] != '*' ) {
						break;
					}
				}
			}
			
			// 왼다리
			if (findHead && i == heart.y) {
				for (int j = heart.y + waist + 1; j < N; j++) {
					if (arr[j][heart.x - 1] == '*') {
						leftLeg++;
					} else if (leftLeg != 0 && arr[j][heart.x - 1] != '*'){
						break;
					}
				}
			}
			
			// 오른다리
			if (findHead && i == heart.y) {
				for (int j = heart.y + waist + 1; j < N; j++) {
					if (arr[j][heart.x + 1] == '*') {
						rightLeg++;
					} else if (rightLeg != 0 && arr[j][heart.x + 1] != '*') {
						break;
					}
				}
			}
			
		}
		
		System.out.println((heart.y + 1) + " " + (heart.x + 1) + "\n" + leftArm + " " + rightArm + " " + waist + " " + leftLeg + " " + rightLeg);
	}

}
