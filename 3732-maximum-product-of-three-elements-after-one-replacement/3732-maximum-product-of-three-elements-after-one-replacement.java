class Solution {
    public long maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for(int i = 0; i < nums.length; i++) {
            int val = Math.abs(nums[i]);
            if(val > max) {
                secondMax = max;
                max = val;
            } else if(val > secondMax) {
                secondMax = val;
            }
        }

        return (long) max * secondMax * 100000;
    }
}