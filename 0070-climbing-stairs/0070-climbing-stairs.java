class Solution {
    public int climbStairs(int n) {
        int prev = 1;
        int curr = 2;

        for(int i = 3; i <= n; i++) {
            int temp = prev + curr;
            prev = curr;
            curr = temp;
        }

        return n == 1 ? 1 : curr;
    }
}