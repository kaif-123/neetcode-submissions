class Solution {
    public int[] twoSum(int[] nums, int target) {
        int p=0;
        int q=nums.length-1;
        while(p<q){
            while(p<q && nums[p]+nums[q]<target){
                p++;
            }
            while(p<q && nums[p]+nums[q]>target){
                q--;
            }
            if(nums[p]+nums[q]==target){
                return new int[]{p+1,q+1};
            }
        }
        return new int[]{0};
    }
}
