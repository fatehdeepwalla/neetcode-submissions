class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> h=new HashSet<>();
        int maxLength=0;
        for(int i=0;i<s.length();i++){
            if(!h.contains(s.charAt(i))){
                h.add(s.charAt(i));
                maxLength=Math.max(maxLength,h.size());
            }
            else{
                h.clear();
                h.add(s.charAt(i));
            }
        }
        return maxLength;
    }
}
