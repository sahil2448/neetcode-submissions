class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder("");

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                sb.append(Character.toLowerCase(ch));
            }
        }
        s = sb.toString();
        int n = s.length();
        for(int i=0;i<sb.length();i++){
            if(s.charAt(i) != s.charAt(n-i-1)){
                return false;
            }
        }

        return true;
    }
}