class Solution {
    public int trap(int[] nums) {
        int n=nums.length;
        int l=0;
        int r=n-1;
        int leftmax=0;
        int rightmax=0;
        int water=0;
        while(l<r){
            leftmax=Math.max(leftmax,nums[l]);
            rightmax=Math.max(rightmax,nums[r]);
            if(leftmax<rightmax){
                water+=leftmax-nums[l];
                l++;
            }
            else{
                water+=rightmax-nums[r];
                r--;
            }
        }
        return water;
    }
}
