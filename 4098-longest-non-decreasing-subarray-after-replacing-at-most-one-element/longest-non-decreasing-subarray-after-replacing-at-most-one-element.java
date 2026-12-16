class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        if(n == 1) return 1;

        int[] l = new int[n];
        int[] r = new int[n];

        l[0] = 1;
        for(int i = 1; i < n; i++) {
            if(nums[i - 1] <= nums[i]) {
                l[i] = l[i - 1] + 1;
            }else {
                l[i] = 1;
            }
        }

        r[n - 1] = 1;
        for(int i = n - 2; i >= 0; i--) {
            if(nums[i + 1] >= nums[i]) {
                r[i] = r[i + 1] + 1;
            }else {
                r[i] = 1;
            }
        }
        
        int count = 1;
        for(int i = 0; i < n; i++) {
            int left = i > 0 ? l[i - 1] : 0;
            int right = i < n - 1 ? r[i + 1] : 0;

            count = Math.max(count, left + 1);
            count = Math.max(count, right + 1);

            if(i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                count = Math.max(count, left + 1 + right);
            }
        }

        return Math.min(count, n);
    }
}