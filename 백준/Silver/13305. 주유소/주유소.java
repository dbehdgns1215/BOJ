import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        long[] distance = new long[N - 1];

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N - 1; i++) {
            distance[i] = Long.parseLong(st.nextToken());
        }

        long[] price = new long[N];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N; i++) {
            price[i] = Long.parseLong(st.nextToken());
        }

        long minPrice = price[0];

        long ans = 0;

        for (int i = 0; i < N - 1; i++) {
            // 현재 주유소가 더 저렴하다면 최저 가격 갱신
            if (price[i] < minPrice) {
                minPrice = price[i];
            }

            ans += minPrice * distance[i];
        }

        System.out.println(ans);
    }
}