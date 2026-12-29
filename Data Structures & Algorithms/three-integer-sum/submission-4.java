class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> sums = new ArrayList();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            Set<Integer> seen = new HashSet<>();
            for (int j = i + 1; j < nums.length; j++) {
                int target = 0 - nums[i] - nums[j];
                if (seen.contains(target)) {
                    sums.add(Arrays.asList(nums[i], target, nums[j]));
                    // skip repeats of nums[j] after a match
                    while (j + 1 < nums.length && nums[j] == nums[j + 1]) j++;
                }

                seen.add(nums[j]);
            }
        }

        return sums;
    }
}
