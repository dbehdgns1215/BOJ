import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.Collections;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[1001];

        int maxH = -1;
        int maxIdx = -1;

        PriorityQueue<Integer> idx = new PriorityQueue<>();
        PriorityQueue<Integer> reverseIdx = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            int L = Integer.parseInt(st.nextToken());
            int H = Integer.parseInt(st.nextToken());

            arr[L] = H;

            if (maxH < H) {
                maxIdx = L;
                maxH = H;
            }

            idx.offer(L);
            reverseIdx.offer(L);
        }

        int ans = 0;

        // 우상향
        int prev = idx.poll();
        int cur = prev;
        int height = arr[prev];

        while (cur != maxIdx) {
            cur = idx.poll();

            ans += (cur - prev) * height;

            if (height < arr[cur]) {
                height = arr[cur];
            }

            prev = cur;
        }

        // 최고점
        ans += arr[maxIdx];

        // 우하향
        prev = reverseIdx.poll();
        cur = prev;
        height = arr[prev];

        while (cur != maxIdx) {
            cur = reverseIdx.poll();

            ans += (prev - cur) * height;

            if (height < arr[cur]) {
                height = arr[cur];
            }

            prev = cur;
        }

        System.out.println(ans);
    }
}