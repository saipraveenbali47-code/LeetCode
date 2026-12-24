class Solution {
    public int bulbSwitch(int n) {
        // int count = 0;
        // int[] bulb = new int[n];
        // for(int i = 1; i <= n; i++){
        //     for(int j = i; j <= n; j += i){
        //         bulb[j - 1] = 1 - bulb[j - 1];
        //     }
        // }
        // for(int i = 0; i < n; i ++){
        //     if(bulb[i] == 1) count++;
        // }
        // return count;
        return (int)(Math.sqrt(n));
    }
}