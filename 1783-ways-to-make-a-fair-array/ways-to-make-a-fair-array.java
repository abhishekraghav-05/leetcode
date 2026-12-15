class Solution {
    public int waysToMakeFair(int[] nums) {
        int n = nums.length;
        int even = 0;
        int odd = 0;
        for(int i = 0; i < n; i++) {
            if(i % 2 == 0) {
                even += nums[i];
            }else {
                odd += nums[i];
            }
        }

        int leftEven = 0;
        int leftOdd = 0;
        int count = 0;

        for(int i = 0; i < n; i++) {
            if(i % 2 == 0) {
                even -= nums[i];
            }else {
                odd -= nums[i];
            }

            if(even + leftOdd == odd + leftEven) {
                count++;
            }

            if(i % 2 == 0) {
                leftEven += nums[i];
            }else {
                leftOdd += nums[i];
            } 
        }

        return count;




        // int n = nums.length;
        // int j = 0;
        // int[] arr = new int[n - 1];
        // int count == 0;
    
        // while(j < n) {
        //     int even = 0; 
        //     int odd = 0;
        //     for(int i = 0; i < n - 1; i++) {
        //         if(i >= j) {
        //             arr[i] = nums[i + 1];
        //         }else {
        //             arr[i] = nums[i];
        //         }
        //     }

        // for(int i = 0; i < n - 1; i++) {
        //     if(i % 2 == 0) {
        //         even += arr[i];
        //     }else {
        //         odd += arr[i];
        //     }
        // }
        //     if(even == odd) {
        //         count++;
        //     }
        //     j++;
        // }
        // return count;
    }
}