class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length()<s1.length())return false;
        Map<Character,Integer> s1map=new HashMap<>();
         Map<Character,Integer> s2map=new HashMap<>();
         for(char ch:s1.toCharArray()){
            s1map.put(ch,s1map.getOrDefault(ch,0)+1);

         }
         int left=0;int count=s1.length();
         for(int right=0;right<s2.length();right++){
            char rightchar=s2.charAt(right);
            s2map.put(rightchar,s2map.getOrDefault(rightchar,0)+1);
            if(s1map.containsKey(rightchar)&&s2map.get(rightchar)<=s1map.get(rightchar)){
                count--;
            }
            if(right-left+1>s1.length()){
                char leftchar=s2.charAt(left);
                if(s1map.containsKey(leftchar)&&s2map.get(leftchar)<=s1map.get(leftchar)) {
                    count++;
                }
                s2map.put(leftchar,s2map.get(leftchar)-1);
                left++;
            }
            if(count==0){
                return true;
            }
         }
         return false;
    }
}