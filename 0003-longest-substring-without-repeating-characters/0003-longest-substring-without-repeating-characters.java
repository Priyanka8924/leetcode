class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int max=0;
        int left=0;
        int right=0;
        while(right<s.length()){
            char right1=s.charAt(right);
           while(set.contains(right1)){
            set.remove(s.charAt(left));
            left++;
           }
          if(!set.contains(right1)){
              set.add(right1);
              max=Math.max(max,right-left+1);
         }
           right++;
        }
        return max;
    }
}