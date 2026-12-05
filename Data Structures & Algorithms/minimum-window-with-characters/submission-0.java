class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character, Integer> map=new HashMap<>();
        
        for(char c: t.toCharArray()){
            map.put(c, map.getOrDefault(c, 0)+1);
        }
        
        String sub="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(map.containsKey(c)){
                HashMap<Character, Integer> tempMap=new HashMap<>();
                tempMap.put(c, 1);
                for(int j=i+1;j<s.length();j++){
                    char x=s.charAt(j);
                    if(map.containsKey(x)){
                        tempMap.put(x, tempMap.getOrDefault(x, 0)+1);
                    }
                    if(check(map,tempMap)){
                        String tempSub=s.substring(i,j+1);
                        if(sub.equals("")) sub=tempSub;
                        if(sub.length()>tempSub.length()) sub=tempSub;
                    }
                }
            }
        }
        return sub;
    }
    public boolean check(HashMap<Character, Integer> map,HashMap<Character, Integer> tempMap){
        for(char c: map.keySet()){
            if(!tempMap.containsKey(c)) return false;
            if(map.get(c)>tempMap.get(c)) return false;
        }
        return true;
    }
}
