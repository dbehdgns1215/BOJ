import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int kbs1 = 0;
        int kbs2 = 0;

        for (int i = 0; i < N; i++) {
            String channel = br.readLine();

            if (channel.equals("KBS1")) {
                kbs1 = i;
            } else if (channel.equals("KBS2")) {
                kbs2 = i;
            }
        }

        StringBuilder sb = new StringBuilder();

        if (kbs1 > kbs2) {
            kbs2++;
        }

        for (int i = 0; i < kbs1; i++) {
            sb.append(1);
        }

        for (int i = 0; i < kbs1; i++) {
            sb.append(4);
        }

        for (int i = 0; i < kbs2; i++) {
            sb.append(1);
        }

        for (int i = 0; i < kbs2 - 1; i++) {
            sb.append(4);
        }

        System.out.println(sb);
    }
}