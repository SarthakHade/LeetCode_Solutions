class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        for(int i = 0;i<nums.length;i++){
            long a = nums[i] , b = nums[i];
            for(int j = i+1;j<nums.length;j++){
                a = Math.min(a,nums[j]);
                b = Math.max(b,nums[j]);
                sum += b-a;
            }
        }
        return sum;
    }
}