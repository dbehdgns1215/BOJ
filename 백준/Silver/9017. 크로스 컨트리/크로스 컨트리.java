import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.StringTokenizer;

public class Main {
	public static class Team implements Comparable<Team>{
		int teamId;
		int count = 0;
		int teamScore = 0;
		int fifthRank = 0;
		int plusCnt = 0;
		
		public Team(int teamId) {
			this.teamId = teamId;
		}
		
		@Override
		public int compareTo(Team o) {
		    if (this.teamScore != o.teamScore) {
		        return Integer.compare(this.teamScore, o.teamScore);
		    }
		    return Integer.compare(this.fifthRank, o.fifthRank);
		}
	}
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		// TODO Auto-generated method stub
		// 한 팀은 여섯 명.
		// 점수 가장 낮은 팀 우승.
		// 동점의 경우에는 다섯 번째 주자가 가장 빨리 들어온 팀 우승.
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int t = Integer.parseInt(br.readLine());
		
		for (int test_case = 0; test_case < t; test_case++) {
			int n = Integer.parseInt(br.readLine());
			
			Team[] teams = new Team[201];
			
			String line = br.readLine();
			
			StringTokenizer st = new StringTokenizer(line);
			
			int teamCnt = 0;
			for (int i = 1; i <= n; i++) {
				int joojaTeamId= Integer.parseInt(st.nextToken());
				
				if (teams[joojaTeamId] == null) {
					teams[joojaTeamId] = new Team(joojaTeamId);
					teams[joojaTeamId].count++;
					teamCnt++;
				} else {
					if (teams[joojaTeamId].count == 4) {
						teams[joojaTeamId].fifthRank = i;
					}
					teams[joojaTeamId].count++;
				}
			}
			
			st = new StringTokenizer(line);
			
			int rankScore = 1;
			for (int i = 1; i <= n; i++) {
				int joojaTeamId= Integer.parseInt(st.nextToken());
				
				if (teams[joojaTeamId].count < 6) continue;
				
				if (teams[joojaTeamId].plusCnt < 4) {
					teams[joojaTeamId].teamScore += rankScore;
					teams[joojaTeamId].plusCnt++;
				}
				rankScore++;
			}
			
            ArrayList<Team> validTeams = new ArrayList<>();

            for (Team team : teams) {
                if (team != null && team.count == 6) {
                    validTeams.add(team);
                }
            }

            Collections.sort(validTeams);
            System.out.println(validTeams.get(0).teamId);
		}
		
	}

}
