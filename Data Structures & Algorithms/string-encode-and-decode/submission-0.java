class Solution {

    public String encode(List<String> strs) {
        int n=strs.size();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            int length=strs.get(i).length();
            sb.append(length).append("#").append(strs.get(i));

        }
        System.out.print(sb);
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String>ans=new ArrayList<>();
        StringBuilder x=new StringBuilder();
        int i=0;
        while(i<str.length()){
            String length="";
            while(str.charAt(i)!='#'){
                length+=str.charAt(i++);
            }
            int r=Integer.parseInt(length);
            if(str.charAt(i)=='#') i++;
            int start=i;
            while(i<start+r){
                x.append(str.charAt(i++));
            }
            ans.add(x.toString());
            x.setLength(0);
        }
        return ans; 
    }
}
