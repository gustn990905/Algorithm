import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	
	static int N; // 숫자의 개수
	static int[] numbers; // 숫자를 저장할 배열
	static int[] operators = new int[4]; // 연산자의 개수
	
	static int max = Integer.MIN_VALUE;
	static int min = Integer.MAX_VALUE;
	
    public static void main(String[] args) throws NumberFormatException, IOException {
    	
    	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    	
    	N = Integer.parseInt(br.readLine());
    	
    	numbers = new int[N];
    	
    	StringTokenizer st = new StringTokenizer(br.readLine());
    	
    	for(int i=0; i<N; i++) {
    		numbers[i] = Integer.parseInt(st.nextToken());
    	}
    	
    	// 연산자의 개수 입력 받기
    	st = new StringTokenizer(br.readLine());
    	
    	for(int i=0; i<4; i++) {
    		operators[i] = Integer.parseInt(st.nextToken());
    	}
    	
    	// 첫 번째 숫자는 이미 선택이기 때문에 1부터 탐색
    	dfs(1, numbers[0]);
    	
    	System.out.println(max);
    	System.out.println(min);
    }
    
    // depth : 가음에 계산할 숫자의 인덱스
    // result : 현재까지 계산 결과
    
    static void dfs(int depth, int result) {
    	// 종료 조건 
    	if(depth == N) {
    		max = Math.max(max, result);
    		min = Math.min(min, result);
    		
    		return;
    	}
    	
    	for(int i=0; i<4; i++) {
    		
    		// 남아 있는 연산자 없으면 건너뛰기
    		if(operators[i] == 0) continue;
    		
    		// 연산자 하나 선택
    		operators[i]--;
    		
    		// 선택한 연산자에 따라 계산
    		switch(i) {
    			case 0: // 덧셈
    				dfs(depth+1, result + numbers[depth]);
    				break;
    				
    			case 1: // 뺄셈
    				dfs(depth+1, result - numbers[depth]);
    				break;
    			
    			case 2: // 곱셈
    				dfs(depth+1, result * numbers[depth]);
    				break;
    				
    			case 3: // 나눗셈
    				dfs(depth+1, result / numbers[depth]);
    				break;
    		}
    		
    		// 백트래킹
    		operators[i]++;
    	}
    }
}