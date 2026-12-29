class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] ans = new int[nums.length];
        for(int i = 0; i < nums.length; i ++){
             ans[i] = -1;
            for(int j = 0; j < nums.length; j ++){
                int index = (i + j) % nums.length;
                if(nums[i] < nums[index]){ ans[i] = nums[index]; break;}
            }
        }
        return ans;
    }
}