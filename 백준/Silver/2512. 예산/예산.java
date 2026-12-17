import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		int[] budgets = new int[N];
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		long totalBudgets = 0;
		
		int maxIndividualBudget = 0;
		
		for (int i = 0; i < N; i++) {
			budgets[i] = Integer.parseInt(st.nextToken());
			totalBudgets += budgets[i];
			maxIndividualBudget = Math.max(maxIndividualBudget, budgets[i]);
		}
	
		int maxbudget = Integer.parseInt(br.readLine());
		
		// 모두가 덜 받으면 되는 상황
		if (totalBudgets <= maxbudget) {
			System.out.println(maxIndividualBudget);
			return;
		}
		
		int avgBudget = maxbudget / N;
		
		while (true) {
			long tempBudgets = 0;
			int passCnt = 0;
			
			// 현재 상한액 기준으로 임시 합 구하기
			for (int i = 0; i < N; i++) {
				if (budgets[i] <= avgBudget) {
					tempBudgets += budgets[i];
					passCnt++;
				} else {
					tempBudgets += avgBudget; // 일단 평균치만 주고 남는 걸 재분배 할거니까
				}
			}
			
			long rest = maxbudget - tempBudgets;
			int remainTeams = N - passCnt; // 상한액 적용받는 남은 지방 수
			
			// 남은 돈이 없거나, 남은 지방들에게 1원씩도 더 줄 수 없으면 종료
			if (remainTeams == 0 || rest < remainTeams) {
				break;
			}
			
			// 남은 돈을 남은 지방 수만큼 똑같이 더 줌
			avgBudget += (int) (rest / remainTeams);
		}
		
		System.out.println(avgBudget);
	}

}
