class Solution {
    public int maxArea(int[] nums) {
        int l=0;
        int r=nums.length-1;
        int area=0;

        while(l<r){
            int len=Math.min(nums[l],nums[r]);
            int width=r-l;
            area=Math.max(area,len*width);
            if(nums[l]<nums[r]) l++;
            else r--;
        }
        return area;
    }
}
