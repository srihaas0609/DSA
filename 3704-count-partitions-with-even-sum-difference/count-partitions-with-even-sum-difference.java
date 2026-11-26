class Solution {
    public int countPartitions(int[] nums) { 
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
        }
        int count = 0;
        int localsum = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            localsum = localsum + nums[i];
            int diff = (sum - localsum) - localsum;
            if (diff % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}