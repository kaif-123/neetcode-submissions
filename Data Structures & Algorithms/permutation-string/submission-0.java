class Solution {
    public boolean checkInclusion(String s1, String s2) {
       int []f1=new int[26];
       int []f2=new int[26];
       if(s1.length() > s2.length())
            return false;
       for(int i=0;i<s1.length();i++){
            f1[s1.charAt(i)-'a']++;
       }
       for(int i=0;i<s1.length();i++){
            f2[s2.charAt(i)-'a']++;
       }
       int l=0;
       int r=s1.length()-1;
       if(Arrays.equals(f1,f2)) return true;
       while(r<s2.length()-1){
            f2[s2.charAt(++r)-'a']++;
            f2[s2.charAt(l)-'a']--;
            l++;
            if(Arrays.equals(f1,f2)) return true;
       }
       return false;
    }
}
