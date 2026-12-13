class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n = s.length();

        shifts[n-1] = shifts[n-1] % 26;
        for(int i = n-2; i >= 0; i--) {
            shifts[i] = (shifts[i] % 26 + shifts[i+1]) % 26;
        }

        char[] arr = s.toCharArray();

        for(int i = 0; i < n; i++) {
            int val = s.charAt(i) + shifts[i];

            if(val > 122) {
                val -= 26;
                arr[i] = (char) val;
            } else {
                arr[i] = (char) val;
            }
        }

        return new String(arr);
    }
}