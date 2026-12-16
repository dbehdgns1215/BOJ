import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	public static class Word implements Comparable<Word> {
		String word;
		int frequent = 0;
		int length;
		
		public Word(String word) {
			this.word = word;
			this.length = word.length();
			frequent++;
		}

		@Override
		public int compareTo(Word o) {
			if (this.frequent != o.frequent) {
				return Integer.compare(o.frequent, this.frequent);
			}
			
			if (this.length != o.length) {
				return Integer.compare(o.length, this.length);
			}
			
			for (int i = 0; i < Math.min(this.word.length(), o.word.length()); i++) {
				char c1 = this.word.charAt(i);
				char c2 = o.word.charAt(i);
				
				if (c1 == c2) continue;
				else return Integer.compare(c1, c2);
			}
			
			return 0;
		}
	}

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		StringBuilder sb = new StringBuilder();
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		Map<String, Integer> m = new HashMap<>();
		Word[] words = new Word[N];
		
		int addIdx = 0;
		for (int i = 0; i < N; i++) {
			String w = br.readLine();
			
			if (w.length() < M) continue;
			
			if (m.get(w) == null) {
				words[addIdx++] = new Word(w);
				m.put(w, addIdx - 1);
			} else {
				int idx = m.get(w);
				words[idx].frequent++;
			}
		}
		
		PriorityQueue<Word> pq = new PriorityQueue<>();
		
		for (int i = 0; i < addIdx; i++) {
			pq.offer(words[i]);
		}
		
		while (!pq.isEmpty()) {
			sb.append(pq.poll().word).append("\n");
		}
		
		System.out.println(sb);
	}

}
