class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minLength = 0;
        int total = 0;
        int left = 0;
        int currentLength = 0;
        for (int right = 0; right < nums.length; right++) {
            total += nums[right];
            while (total >= target) {
                currentLength = right - left + 1;
                minLength = minLength == 0 ? currentLength : Math.min(currentLength, minLength);
                total -= nums[left];
                left++;
            }
        }

        return minLength;
    }
}