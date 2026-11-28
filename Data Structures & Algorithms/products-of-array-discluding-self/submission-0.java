class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int countZeroes=0;
        int idxZero=0;
        int product=1;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                countZeroes++;
                idxZero=i;
                continue;
            }
            product*=nums[i];
        }
        System.out.print(product);
        int ans[]=new int[n];
        for(int i=0;i<n;i++){
            if(countZeroes>1){
                ans[i]=0;
            }
            else if(countZeroes==1){
                if(i==idxZero){
                    ans[i]=product;
                }else{
                    ans[i]=0;
                }
            }else{
                ans[i]=product/nums[i];
            }
        }
        return ans;
    }
}  
