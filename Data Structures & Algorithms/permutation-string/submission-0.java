class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashSet<Character> h1=new HashSet<>();
        HashSet<Character> h2=new HashSet<>();

        for(int i=0;i<s1.length();i++){
            h1.add(s1.charAt(i));
        }

        for(int i=0;i<s2.length();i++){
            h2.add(s2.charAt(i));
        }

        for(Character c: h1){
            if(!h2.contains(c)) return false;
        }

        int first_match=0;
        for(int i=0;i<s2.length();i++){
            if(h1.contains(s2.charAt(i))) {
                first_match=i;
                break;
            }
        }

        for(int i=0;i<s1.length();i++){
            if(!h1.contains(s2.charAt(first_match+i))) return false;
            h1.remove(s2.charAt(first_match+i));
        }

        return true;
    }
}
