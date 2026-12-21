import java.util.Scanner;

public class Main {
	
	static int cnt1 = 0;
	static int cnt2 = 0;
	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        
        fib1(n);
        fib2(n);
        
        System.out.println(cnt1 + " " + cnt2);
    }
    
    // 재귀함수
    static int fib1(int n) {
    	if(n == 1 || n == 2) {
    		cnt1++;
    		return 1;
    	}
    	
    	return fib1(n-1) + fib1(n-2);
    }
    
    // 동적 계획법
    static int fib2(int n) {
    	int[] dp = new int[n+1];
    	
    	dp[1] = 1;
    	dp[2] = 1;
    	
    	for(int i=3; i<=n; i++) {
    		cnt2++;
    		dp[i] = dp[i-1] + dp[i-2];
    	}
    	
    	return dp[n];
    }
}