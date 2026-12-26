class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int cursum = 0;
        int min = Integer.MAX_VALUE;
        int left = 0;
        int curmin=0;
        for (int right = 0; right < nums.length; right++) {

            cursum = cursum + nums[right];

            while (cursum >= target) {

                curmin = right - left + 1;

                min = Math.min(curmin, min);

                cursum = cursum - nums[left];

                left++;
            }
        }

        if (min == Integer.MAX_VALUE) {
            return 0;
        }

        return min;
    }
}