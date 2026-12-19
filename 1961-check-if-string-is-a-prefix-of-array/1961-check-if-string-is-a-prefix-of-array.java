class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str = "";
        for(String S : words) {
            str = str + S;

            if(str.equals(s)) {
                return true;
            }

            if(str.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}