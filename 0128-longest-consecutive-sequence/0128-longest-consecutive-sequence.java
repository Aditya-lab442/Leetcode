class Solution {
    public int longestConsecutive(int[] nums) {
        int ans = 0;
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        for (int num : set) {
            if (set.contains(num - 1)) {
                continue;
            }
            int cs = 1;
            int temp = num + 1;
            while (set.contains(temp)) {
                cs++;
                temp++;
            }
            ans = Math.max(ans, cs);
        }
        return ans;
    }
}