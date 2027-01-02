class Solution {
    public int secondHighest(String s) {
        int secondHigh = -1;
        int high = -1;
        for(int i = 0; i < s.length(); i ++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int digit = ch - '0';
                if(digit > high){
                    secondHigh = high;
                    high = digit;
                }
                else if(digit < high && digit > secondHigh){
                    secondHigh = digit;
                }
            }
        }
       
        
        return secondHigh == -1 ? -1 : secondHigh;
    }
}