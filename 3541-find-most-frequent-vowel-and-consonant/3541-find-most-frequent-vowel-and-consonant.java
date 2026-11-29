class Solution {
    public int maxFreqSum(String s) {
        HashMap<Character,Integer> v_map = new HashMap<>();
        HashMap<Character,Integer> c_map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')v_map.put(c,v_map.getOrDefault(c,0)+1);
            else{
                c_map.put(c,c_map.getOrDefault(c,0)+1);
            }
        }
        int v_max = 0;
        int c_max = 0;
        for(Map.Entry<Character,Integer> entry : v_map.entrySet()){
            if(entry.getValue()>v_max)v_max=entry.getValue();
        }
        for(Map.Entry<Character,Integer> entry : c_map.entrySet()){
            if(entry.getValue()>c_max)c_max = entry.getValue();
        }
        return v_max + c_max;

    }
}