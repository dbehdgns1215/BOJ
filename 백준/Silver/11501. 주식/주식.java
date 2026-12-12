import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());

        for (int test_case = 0; test_case < T; test_case++) {
            int N = Integer.parseInt(br.readLine());

            StringTokenizer st = new StringTokenizer(br.readLine());

            int[] days = new int[N];
            for (int i = 0; i < N; i++) {
                days[i] = Integer.parseInt(st.nextToken());
            }

            int maxDays = days[N - 1];
            long ans = 0;
            for (int i = N - 2; i >= 0; i--) {
                if (maxDays < days[i]) {
                    maxDays = days[i];
                } else {
                    ans += maxDays - days[i];
                }
//                System.out.println("1 " + ans);
            }

            System.out.println(ans);
        }


    }
}
