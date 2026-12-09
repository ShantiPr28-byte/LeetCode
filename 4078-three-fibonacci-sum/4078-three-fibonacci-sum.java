class Solution {
    public boolean threeFibonacciSum(int n) {
        if(n == 2) return true;

        int prev2 = 0;
        int prev = 1;
        int curr = 1;
        int sum = 0;
        
        for(int i = 3; i <= n; i++) {
            int temp = curr + prev;
            prev2 = prev;
            prev = curr;
            curr = temp;

            sum = prev2 + prev + curr;
            if(sum > n) return false;
            if(sum == n) return true;
        }

        return false;
    }
}