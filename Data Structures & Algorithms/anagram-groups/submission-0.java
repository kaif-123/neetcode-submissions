class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n=strs.length;
        HashMap<String,List<String>>mp=new HashMap<>();
        for(int i=0;i<n;i++){
            String s=strs[i];
            int fre[]=new int[26];
            for(int j=0;j<s.length();j++){
                int x=s.charAt(j)-'a';
                fre[x]++;
            }
            StringBuilder sb=new StringBuilder();
            for(int k=0;k<26;k++){
                sb.append(fre[k]).append("*");
            }
            if(!mp.containsKey(sb.toString())){
                List<String>ans=new ArrayList<>();
                ans.add(s);
                mp.put(sb.toString(),ans);
            }
            else{
                mp.get(sb.toString()).add(s);
            }
        }
        return new ArrayList<>(mp.values());
    }
}
