class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int[] count = new int[nums.length + 1];
        count[0] = 1;
        int sum = 0, result = 0;
        for (int n : nums) {
            sum += n;
            if (sum >= goal) {
                result += count[sum - goal];
            }
            count[sum]++;
        }
        return result;
    }
}
        