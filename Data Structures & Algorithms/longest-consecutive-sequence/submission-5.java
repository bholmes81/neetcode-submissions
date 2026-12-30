class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int left = 0;
        int curr = 0;
        int longestCon = nums.length > 0 ? 1 : 0;
        for (int right = 1; right < nums.length; right++) {
            if (nums[left] + 1 == nums[right]) {
                curr = curr == 0 ? 2 : curr + 1;
                longestCon = Math.max(curr, longestCon);
                left++;
            } else if (nums[left] == nums[right]){
                left++;
            } else {
                left = right;
                curr = 0;
            }
        }
        return longestCon;
    }
}
