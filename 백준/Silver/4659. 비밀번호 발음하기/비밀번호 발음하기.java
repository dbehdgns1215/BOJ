import java.io.BufferedReader;
import java.io.IOError;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String str = br.readLine();
		
		StringBuilder sb = new StringBuilder();
		
		while (str != null && !str.equals("end")) {
			boolean isOkay = true;
			
			int size = str.length();
			
			int moCnt = 0;
			int jaCnt = 0;
			
			int moStreak = 0;
			int jaStreak = 0;
			
			char prevChar = ' ';
			
			for (int i = 0; i < size; i++) {
				char c = str.charAt(i);
				
				// 모음 하나를 반드시 포함하여야 한다.
				if (c == 'a' || c  == 'e' || c == 'i' || c == 'o' || c == 'u') {				
					
					// 전 문자도 모음
					if (prevChar == 'a' || prevChar  == 'e' || prevChar == 'i' || prevChar == 'o' || prevChar == 'u') {
						moStreak++;
					} else if (prevChar != ' '){ // 전 문자가 자음이면서 동시에 공백이 아님.
						moStreak = 1;
						jaStreak = 0;
					} else {
						// 첫 문자인 경우
						moStreak++;
					}
					
					moCnt++;
				} else {
					// 전 문자도 자음
					if (prevChar != ' ' && (prevChar != 'a' || prevChar  != 'e' || prevChar != 'i' || prevChar != 'o' || prevChar != 'u')) {
						jaStreak++;
					} else if (prevChar != ' ' && (prevChar == 'a' || prevChar  == 'e' || prevChar == 'i' || prevChar == 'o' || prevChar == 'u')) { // 전 문자가 모음이면서 공백 아님.
						jaStreak = 1;
						moStreak = 0;
					} else {
						jaStreak++;
					}
					
					jaCnt++;
				}

				
				// 모음 3개 또는 자음 3개 연속으로 오면 안된다.
				if (jaStreak >= 3 || moStreak >= 3) {
					isOkay = false;
					break;
				}
				
				// 같은 글자가 연속적으로 두 번 오면 안되나, ee oo는 허용
				if (prevChar == c) {
					// ee oo 예외
					if (prevChar == 'e' || prevChar == 'o') isOkay = true;
					else {
						isOkay = false;
						break;
					}
				}
				
				prevChar = c;
				
//				System.err.println(c + " " + moStreak + " " + moCnt + " vs " + jaStreak + " " + jaCnt);
			}
			
			if (moCnt == 0) isOkay = false;
			
			if (!isOkay) {
				sb.append("<").append(str).append(">").append(" is not acceptable.\n");
			} else {
				sb.append("<").append(str).append(">").append(" is acceptable.\n");
			}
			
			str = br.readLine();

		}
		
		System.out.println(sb);
			
	}
}
