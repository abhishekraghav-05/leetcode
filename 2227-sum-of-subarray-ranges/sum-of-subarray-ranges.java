class Solution {
    public long subArrayRanges(int[] nums) {
        int i = 0;
        long range = 0;
        while(i < nums.length) {
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            int j = i;

            while(j < nums.length) {
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);

                range += max - min;
                j++;
            }
            i++;
        }

        return range;
    }
}