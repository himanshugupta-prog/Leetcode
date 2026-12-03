class Solution {
    public String reverseWords(String s) {
        String ans = "";
        String[] sl = s.trim().split("\\s+");
        for(int i=sl.length-1;i>=0;i--){
            ans+=sl[i];
            if(i>0)ans+=" ";
        }
        return ans;
    }
}