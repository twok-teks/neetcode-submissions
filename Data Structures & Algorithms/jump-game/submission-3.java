class Solution {
    public boolean canJump(int[] nums) {
        int position = 0;

        while (position < nums.length) {
            int jump = nums[position];

            if (position + jump >= nums.length - 1) {
                return true;
            } else {
                int jumpTo = -1;
                int currMax = 0;

                for (int i = position + 1; i <= position + jump; i++) {
                    if (i + nums[i] > currMax) {
                        currMax = i + nums[i];
                        jumpTo = i;
                    }
                }

                if (jumpTo == -1) {
                    return false;
                } else {
                    position = jumpTo;
                }
            }
        }
        return true;
    }
}