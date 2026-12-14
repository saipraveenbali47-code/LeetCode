class Solution {
    public String replaceDigits(String s) {
        String res = "";
        for(int i = 0; i < s.length(); i ++){
            if(i % 2 == 0) res += s.charAt(i);
            else{
                int a = s.charAt(i) - '0';
                char b = (char)(s.charAt(i - 1) + a);
                res += b;
            }
        }
        return res;
    }
}