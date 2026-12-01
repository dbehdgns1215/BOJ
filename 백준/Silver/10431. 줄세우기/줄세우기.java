import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        int P = Integer.parseInt(br.readLine());
        
        for (int tc = 0; tc < P; tc++) {
        	int ans = 0;
        	
        	StringTokenizer st = new StringTokenizer(br.readLine());
        	
        	int T = Integer.parseInt(st.nextToken());
        	
        	int[] height = new int[20];
        	
        	for (int i = 0; i < 20; i++) {
        		height[i] = Integer.parseInt(st.nextToken());
        	}
        	
        	int maxIdx = 1;
        	
        	int[] line = new int[20];
        	
        	line[0] = height[0];
        	
        	for (int i = 1; i < 20; i++) {
        	    int target = height[i];
        	    int find = maxIdx - 1;

        	    while (find >= 0 && line[find] > target) {
        	        line[find + 1] = line[find];
        	        ans++;
        	        find--;
        	    }

        	    line[find + 1] = target;
        	    maxIdx++;
        	}
        	
        	sb.append(T).append(" ").append(ans).append("\n");
        }
        
        System.out.print(sb);
	}
}