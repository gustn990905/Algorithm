import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	
	static int N; // 사람 수
	static int[][] S; // 능력치
	static boolean[] visited; // 팀 선택여부
	
	static int min = Integer.MAX_VALUE;
	
    public static void main(String[] args) throws NumberFormatException, IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        N = Integer.parseInt(br.readLine());
        
        S  = new int[N][N];
        visited = new boolean[N];
        
        for(int i=0; i<N; i++) {
        	StringTokenizer st = new StringTokenizer(br.readLine());
        	for(int j=0; j<N; j++) {
        		S[i][j] = Integer.parseInt(st.nextToken());
        	}
        }
        
        dfs(0, 0);
        
        System.out.println(min);
    }
    
    static void dfs(int start, int depth) {
    	// 최솟값이 0이면 더 탐색할 필요 없음
    	if(min == 0) return;
    	
    	// N/2명을 모두 선택한 경우
    	if(depth == N/2) {
    		calculate();
    		return;
    	}
    	
    	for(int i=start; i<N; i++) {
    		visited[i] = true;
    		
    		dfs(i+1, depth+1);
    		
    		visited[i] = false;
    	}
    }
    
    static void calculate() {
    	int startTeam = 0;
    	int linkTeam = 0;
    	
    	for(int i=0; i<N; i++) {
    		for(int j=i+1; j<N; j++) {
    			if(visited[i] && visited[j]) startTeam += S[i][j] + S[j][i];
    			else if(!visited[i] && !visited[j]) linkTeam += S[i][j] + S[j][i];
    		}
    	}
    	
    	int diff = Math.abs(startTeam - linkTeam);
    	
    	min = Math.min(min, diff);
    }
}