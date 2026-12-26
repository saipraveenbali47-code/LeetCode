class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
         int[] freq = new int[101];
         for(Integer i : bulbs){
            freq[i] ++;
         }
         List<Integer> res = new ArrayList<>();
         for(int i = 0; i < freq.length; i ++){
            if(freq[i] % 2 != 0) res.add(i);
         }
         return res;
    }
}