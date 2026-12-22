class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] arr=s.split(" ");
        Map<Character,String> map=new HashMap<>();
        if(pattern.length()!=arr.length){
            return false;
        }
        for(int i=0;i<pattern.length();i++){
            char ch =pattern.charAt(i);
            String s1=arr[i];
            if(map.containsKey(ch)){
                if(!s1.equals(map.get(ch))){
                    return false;
                }
            }
            else if(map.containsValue(s1)){
                return false;
            }
            else {
                map.put(ch,s1);
            }
        }
        return true ;
    }
}