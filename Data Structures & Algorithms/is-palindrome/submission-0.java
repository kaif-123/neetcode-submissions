class Solution {
    public boolean isPalindrome(String s) {
        int p=0;
        int q=s.length()-1;
        while(p<q){
            char ch1=s.charAt(p);
            char ch2=s.charAt(q);
            if(Character.isLetterOrDigit(ch1) && Character.isLetterOrDigit(ch2) && Character.toLowerCase(ch1)==Character.toLowerCase(ch2)){
                p++;
                q--;
            }
            else if(!Character.isLetterOrDigit(ch1)){
                p++;
            }
            else if(!Character.isLetterOrDigit(ch2)){
                q--;
            }
            else{
                return false;
            }
        }
        return true;
    }
}