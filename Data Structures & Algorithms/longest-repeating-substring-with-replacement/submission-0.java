class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int l=0;
        int r=0;
        int max=0;
        int len=0;
        int ans=0;
        int count[]=new int[26];
        while(r<n){
            count[s.charAt(r)-'A']++;
            max=Math.max(max,count[s.charAt(r)-'A']);
            while((r-l+1)-max>k){
                count[s.charAt(l)-'A']--;
                l++;
            }
            ans=Math.max(ans,r-l+1);
            r++;
        }
        return ans;
    }
}
