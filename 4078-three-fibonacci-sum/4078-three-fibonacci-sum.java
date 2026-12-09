class Solution {
    public boolean threeFibonacciSum(int n) {
        int t1 = 0;
        int t2 = 1;
        int sum = 2*(t1+t2);

        while(sum <= n) {
            if(sum == n) return true;

            int temp = t1 + t2;
            t1 = t2;
            t2 = temp;
            sum = 2*(t1+t2);
        }

        return false;
    }
}