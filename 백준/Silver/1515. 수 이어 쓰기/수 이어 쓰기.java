import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String number = br.readLine();

        int idx = 0;
        int num = 0;

        while (idx < number.length()) {
            num++;

            String cur = String.valueOf(num);

            for (int i = 0; i < cur.length(); i++) {

                if (cur.charAt(i) == number.charAt(idx)) {
                    idx++;
                }

                if (idx == number.length()) {
                    break;
                }
            }
        }

        System.out.println(num);
    }
}