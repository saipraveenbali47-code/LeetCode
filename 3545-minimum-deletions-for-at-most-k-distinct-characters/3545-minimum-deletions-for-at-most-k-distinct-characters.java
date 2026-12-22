class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(int i = 0; i < s.length(); i ++){
            freq[s.charAt(i) - 'a']++;
        }
        int ans = 0;
        int d = 0;
        List<Integer> res = new ArrayList<>();
        for(int i : freq){
            if(i > 0){
                d++;
                res.add(i);
            }
        }
        d -= k;
        if(d <= 0) return 0;
        Collections.sort(res);
        for(int i = 0; i < d; i ++){
            ans += res.get(i);
        }
        return ans;
    }
}