class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int max = 0;
        int i = 0;
        int j = nums.length-1;
        while(i<j){
            int sum1 = nums[i] + nums[j];
            i++;
            j--;
            max = Math.max(sum1,max);
            
        }
        return max;
    }
}