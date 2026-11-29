class Solution {
    public int maxSubArray(int[] nums) {
        int currSum = nums[0];
        int currMax = nums[0];

        for(int i = 1; i < nums.length; i++){
            currSum = Math.max(nums[i], currSum + nums[i]);
            currMax = Math.max(currSum, currMax);
        }
        
        return currMax;
    }
}
