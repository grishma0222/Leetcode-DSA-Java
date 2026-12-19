class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> arr=new HashMap<>();
        if(s.length()!=t.length()){
            return false;
        }
      
            for(char val:s.toCharArray()){  
                arr.put(val,arr.getOrDefault(val,0)+1);
            }
            for(char val2:t.toCharArray()){
                arr.put(val2,arr.getOrDefault(val2,0)-1);
            }
            boolean f=true;
            for(int val3 : arr.values()){
                if(val3!=0){
                    f=false;
                    break;
                }
            }
        return f;
    }
}