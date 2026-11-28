class Solution {
    public boolean isAnagram(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(n!=m) return false;
        HashMap<Character,Integer>mp=new HashMap<>();
        for(int i=0;i<n;i++){
            if(!mp.containsKey(s.charAt(i))){
                mp.put(s.charAt(i),1);
            }
            else{
                mp.put(s.charAt(i),mp.get(s.charAt(i))+1);
            }
        }
        for(int i=0;i<n;i++){
            if(!mp.containsKey(t.charAt(i))){
                mp.put(t.charAt(i),1);
            }
            else{
                mp.put(t.charAt(i),mp.get(t.charAt(i))-1);
            }
        }
        for(var e:mp.values()){
            if(e!=0) return false;
        }
        return true;

    }
}
