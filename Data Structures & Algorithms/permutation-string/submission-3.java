class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character, Integer> h1=new HashMap<>();
        HashMap<Character, Integer> h2=new HashMap<>();

        for(int i=0;i<s1.length();i++){
            char c=s1.charAt(i);
            h1.put(c, h1.getOrDefault(c, 0)+1);
        }

        for(int i=0;i<s2.length();i++){
            char c=s2.charAt(i);
            h2.put(c, h2.getOrDefault(c, 0)+1);
        }

        for(Character c: h1.keySet()){
            Integer i1=h1.get(c);
            Integer i2=h2.get(c);
            if(!i1.equals(i2)) return false;
        }

        int l=0;
        int r=0;
        for(int i=0;i<s2.length();i++){
            if(h1.containsKey(s2.charAt(i))) {
                r++;
                if(r-l+1==s1.length()) return true;
            }
            else{
                l=i;
                r=i;
            }
        }

        return false;
    }
    
}
