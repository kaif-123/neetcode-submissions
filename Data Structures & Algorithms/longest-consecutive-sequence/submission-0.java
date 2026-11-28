class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>hs=new HashSet<>();
        for(int i:nums) hs.add(i);
        int max=0;
        for(int i=0;i<nums.length;i++){
            if(!hs.contains(nums[i]-1)){
                int length=1;
                int st=nums[i];
                while(hs.contains(st+1)){
                    st++;
                    length++;
                }
                max=Math.max(max,length);
            }
        }
        return max;
    }
}
