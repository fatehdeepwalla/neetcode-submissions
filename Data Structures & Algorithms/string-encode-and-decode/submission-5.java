class Solution {

    public String encode(List<String> strs) {
        
        StringBuilder sb=new StringBuilder();

        for(String s : strs){
            sb.append(s.length());
            sb.append("#");
            sb.append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {

        List<String> result=new ArrayList<>();
        int length;
        int index1=0;
        int index2=0;
        for(;index2<str.length();index2++){
            while(str.charAt(index2)!='#') index2++;
            length=Integer.parseInt(str.substring(index1,index2));

            
            index1=index2+1;
            index2=index2+length+1;

            if(length==0) {
                result.add("");
                continue;
            }
            String s=str.substring(index1,index2);
            result.add(s); 
            index1=index2;
        }
        return result;
    }
}
