class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        HashMap<Integer,Integer>mp=new HashMap<>();
        for(int i=0;i<n;i++){
            int partner=target-nums[i];
            if(!mp.containsKey(partner)){
                mp.put(nums[i],i);
            }
            else{
                return new int[]{mp.get(partner),i};
            }
        }
        return new int[]{0};
    }
}
