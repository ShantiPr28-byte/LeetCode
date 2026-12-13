class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n = s.length();
        char[] arr = s.toCharArray();

        int sum = 0;

        for(int i = n - 1; i >= 0; i--) {
            sum = (sum + shifts[i] % 26) % 26;

            arr[i] = (char) ('a' + (arr[i] - 'a' + sum) % 26);
        }

        return new String(arr);
    }
}