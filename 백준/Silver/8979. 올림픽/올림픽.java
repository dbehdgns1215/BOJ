import java.util.*;
import java.io.*;

public class Main {
    public static class Team implements Comparable<Team>{
        int idx;
        int gold;
        int silver;
        int bronze;
        int scoreSum = 0;
        int rank;

        public Team(int idx, int gold, int silver, int bronze) {
            this.idx = idx;
            this.gold = gold;
            this.silver = silver;
            this.bronze = bronze;

            scoreSum = (gold * 23) + (silver * 13) + (bronze * 3);
        }

        @Override
        public int compareTo(Team o) {
            if (this.gold == o.gold) {
                if (this.silver == o.silver) {
                    if (this.bronze == o.bronze) {
                        return 1;
                    } else {
                        return Integer.compare(o.bronze, this.bronze);
                    }
                } else {
                    return Integer.compare(o.silver, this.silver);
                }
            } else {
                return Integer.compare(o.gold, this.gold);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        // 1. 금메달 수가 더 많은 나라
        // 2. 금메달 수가 같으면, 은메달 수가 더 많은 나라
        // 3. 금, 은메달 수가 모두 같으면, 동메달 수가 더 많은 나라
        // 4. 금은동 같으면 두 나라의 등수 동일. (공동 N등) NOT DENSE

        // 각 국가는 1부터 N 사이의 정수

        st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        PriorityQueue<Team> nations = new PriorityQueue<>();

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            int idx = Integer.parseInt(st.nextToken());
            int gold = Integer.parseInt(st.nextToken());
            int silver = Integer.parseInt(st.nextToken());
            int bronze = Integer.parseInt(st.nextToken());

            nations.offer(new Team(idx, gold, silver, bronze));
        }

        Team[] teams = new Team[N];
        teams[0] = nations.poll();
        teams[0].rank = 1;
//        System.out.println(teams[0].idx + "번 국가 " + teams[0].rank + "등 ");
        
        int skipRank = 1;
        
        for (int i = 1; i < N; i++) {
            Team cur = nations.poll();
            teams[i] = cur;
            if (teams[i - 1].scoreSum == cur.scoreSum && teams[i - 1].gold == cur.gold && teams[i - 1].silver == cur.silver && teams[i - 1].bronze == cur.bronze) {
                teams[i].rank = teams[i - 1].rank;
                skipRank++;
            } else {
                teams[i].rank = teams[i - 1].rank + skipRank;
                skipRank = 1;
            }

//            System.out.println(teams[i].idx + "번 국가 " + teams[i].rank + "등 ");
        }
        
        for (int i = 0; i < N; i++) {
        	if (teams[i].idx == K) {
        		System.out.println(teams[i].rank);        		
        	}
        }
        
    }
}
