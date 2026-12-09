class Solution {
    public int fib(int n) {
        if(n <= 1) return n;
        
        int[] dp = new int[n+1];
        int prev = 0;
        int curr = 1;

        for(int i = 2; i <= n; i++) {
            int temp = prev + curr;
            prev = curr;
            curr = temp;
        }

        return curr;
    }
}