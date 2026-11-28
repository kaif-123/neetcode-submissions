class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0;
        int r=0;
        int n=s.length();
        HashSet<Character>hs=new HashSet<>();
        int len=0;
        while(r<n){
            if(!hs.contains(s.charAt(r))){
                hs.add(s.charAt(r));
                r++;
                len=Math.max(r-l,len);
            }
            else{
                hs.remove(s.charAt(l));
                l++;
            }
        }
        return len;
    }
}
