class TimeMap {

    HashMap<String, ArrayList<pairValue>> map;

    public TimeMap() {
        map= new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(map.get(key)==null){
            ArrayList<pairValue> arr=new ArrayList<>();
            map.put(key, arr);
        }
        pairValue p=new pairValue(timestamp, value);
        map.get(key).add(p);
    }
    
    public String get(String key, int timestamp) {
        String result="";
        pairValue x=null;
        int max=Integer.MIN_VALUE;

        for(pairValue p: map.get(key)){
            if(p.timestamp()<=timestamp){
                if(p.timestamp()>max){
                    max=p.timestamp();
                    x=p;
                }
            }
        }
        if(x!=null) result=x.value();
        return result;
    }

    record pairValue(int timestamp, String value){}
}
