class Solution {
    public int search(int[] nums, int target) {
        int n=nums.length;
        int lo=0;
        int hi=n-1;
        int ans=0;
        while(lo<=hi){
            int mid=(lo+hi)/2;
            System.out.print(mid+" ");
            if(nums[mid]==target) return mid;
            else if(nums[mid]<target) lo=mid+1;
            else hi=mid-1;
        }
        if(ans==0) return -1;
        else return ans;
    }
}
