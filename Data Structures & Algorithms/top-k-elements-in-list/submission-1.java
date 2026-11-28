class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer>mp=new HashMap<>();
        for(int i=0;i<n;i++){
            if(!mp.containsKey(nums[i])){
                mp.put(nums[i],1);
            }
            else{
                mp.put(nums[i],mp.get(nums[i])+1);
            }
        }
        System.out.println(mp);
        List<Integer>[]bucket=new ArrayList[n+1];
        for(var e:mp.entrySet()){
            int fre=e.getValue();
            int num=e.getKey();
            if(bucket[fre]==null){
                bucket[fre]=new ArrayList<>();
            }
            bucket[fre].add(num);
        }
        int ans[]=new int[k];
        int count=0;
        for(int i=n;i>=0;i--){
            if(bucket[i]!=null){
                for(var num:bucket[i]){
                    ans[count++]=num;
                    if(count==k) return ans;
                }
            }
        }
        return ans;
    }
}
