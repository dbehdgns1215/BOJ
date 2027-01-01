import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	
	public static class Player implements Comparable<Player> {
	    int level;
	    String name;
	    
	    public Player(int level, String name) {
	    	this.level = level;
	    	this.name = name;
	    }

	    @Override
	    public int compareTo(Player o) {
	        return this.name.compareTo(o.name);
	    }
	}

	public static class GameRoom {
		int maxPlayer;
		int maxLevel;
		int minLevel;
		PriorityQueue<Player> pq = new PriorityQueue<>();
		
		public GameRoom(int maxPlayer, int maxLevel, int minLevel) {
			this.maxPlayer = maxPlayer;
			this.maxLevel = maxLevel;
			this.minLevel = minLevel;
		}
	}

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		StringBuilder sb = new StringBuilder();
		
		int p = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());

		GameRoom[] gameRooms = new GameRoom[301];
		int gameRoomsIdx = 0;
		
		for (int i = 0; i < p; i++) {
			st = new StringTokenizer(br.readLine());
			
			int lv = Integer.parseInt(st.nextToken());
			String name = st.nextToken();

			Player curPlayer = new Player(lv, name);
			
			if (i == 0) {
				gameRooms[0] = new GameRoom(m, curPlayer.level + 10, curPlayer.level - 10);
				gameRooms[0].pq.offer(curPlayer);
				gameRoomsIdx++;
				continue;
			}
			
			boolean isNotEnter = true;
			
			for (int j = 0; j < gameRoomsIdx; j++) {
				if (gameRooms[j].pq.size() == m) continue;

				if (gameRooms[j].maxLevel >= curPlayer.level && gameRooms[j].minLevel <= curPlayer.level) {
					gameRooms[j].pq.offer(curPlayer);
					isNotEnter = false;
					break;
				}
			}
			
			if (isNotEnter) {
				gameRooms[gameRoomsIdx] = new GameRoom(m, curPlayer.level + 10, curPlayer.level - 10);
				gameRooms[gameRoomsIdx].pq.offer(curPlayer);
				gameRoomsIdx++;
			}
		}
		
		for (int i = 0; i < gameRoomsIdx; i++) {
			int cnt = gameRooms[i].pq.size();
			if (cnt == m) sb.append("Started!").append("\n");
			else sb.append("Waiting!").append("\n");
			
			while(!gameRooms[i].pq.isEmpty()) {
				Player cur = gameRooms[i].pq.poll();
				sb.append(cur.level).append(" ").append(cur.name).append("\n");
			}

		}
		
		System.out.println(sb);
	}

}
