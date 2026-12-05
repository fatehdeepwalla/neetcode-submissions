class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character, Integer> h1=new HashMap<>();
        HashMap<Character, Integer> h2=new HashMap<>();

        for(int i=0;i<s1.length();i++){
            char c=s1.charAt(i);
            h1.put(c, h1.getOrDefault(c, 0)+1);
        }

        int l=0;
        int r=0;
        HashMap<Character, Integer> temp=new HashMap<>();

        for(int i=0;i<s2.length();i++){
            char c=s2.charAt(i);
            if(h1.containsKey(c)) {
                r++;
                temp.put(c, temp.getOrDefault(c, 0)+1);
                if(r-l==s1.length() && temp.equals(h1)) return true;
            }
            else{
                l=i;
                r=i;
                temp.clear();
            }
        }

        return false;
    }
    
}
