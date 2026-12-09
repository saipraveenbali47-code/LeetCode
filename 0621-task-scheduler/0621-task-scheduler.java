class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        int maxFreq = Integer.MIN_VALUE;
        int tmax = 0;
        for(char c : tasks){
            freq[c - 'A']++;
            maxFreq = Math.max(maxFreq, freq[c - 'A']);
        }
        for(int i : freq){
            if(i == maxFreq) tmax ++;
        }
        int frameSize = (maxFreq - 1) * (n + 1) + tmax;
        return Math.max(frameSize, tasks.length);
    }
}