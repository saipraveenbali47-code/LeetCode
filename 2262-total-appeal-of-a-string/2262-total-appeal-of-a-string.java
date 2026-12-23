class Solution {
    public long appealSum(String s) {
        long ans = 0;
        int[] last = new int[26];
        Arrays.fill(last, -1);
        for(int i = 0; i < s.length(); i ++){
            int ch = s.charAt(i) - 'a';
            int prev = last[ch];
            ans += (long) (i - prev) * (s.length() - i);
            last[ch] = i;
        }
        return ans;
    }
}