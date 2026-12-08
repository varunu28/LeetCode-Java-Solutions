class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int[] updated = new int[n];
        System.arraycopy(nums, 0, updated, 0, n);
        while (k-- > 0) {
            for (int i = 0; i < n; i++) {
                if (i > 0 && nums[i] > nums[i - 1]) {
                    updated[i]++;
                }
                if (i < n - 1 && nums[i] <= nums[i + 1]) {
                    updated[i]--;
                }
            }
            System.arraycopy(updated, 0, nums, 0, n);
        }
        return updated;
    }
}
