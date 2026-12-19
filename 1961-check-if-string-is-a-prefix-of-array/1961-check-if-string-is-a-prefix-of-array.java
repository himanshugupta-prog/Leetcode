class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(String t:words){
            sb.append(t);
            if(s.equals(sb.toString()))return true;
        }
        return false;
    }
}