class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>mp=new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            int partner=target-nums[i];
            if(mp.containsKey(partner)){
                return new int[]{mp.get(partner),i};
            }
            mp.put(nums[i],i);
        }
        return new int[]{-1};
    }
}
