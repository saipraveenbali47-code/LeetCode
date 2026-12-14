class Solution {
    public long maxProduct(int[] nums) {
        long largest = Integer.MIN_VALUE;
        long secondLarge = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            nums[i] = Math.abs(nums[i]);
            if(nums[i] > largest){ secondLarge = largest; largest = nums[i];}
            else if(nums[i] > secondLarge) secondLarge = nums[i];
        }
        return largest * secondLarge * 100000L;
    }
}