class TimeMap {

    HashMap<pairKey, String> map;

    public TimeMap() {
        map= new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        pairKey p=new pairKey(key, timestamp);
        map.put(p,value);
    }
    
    public String get(String key, int timestamp) {
        String result="";
        pairKey x=null;
        int max=Integer.MIN_VALUE;

        for(pairKey p: map.keySet()){
            if(key.equals(p.key()) && p.timestamp()<=timestamp){
                if(p.timestamp()>max){
                    max=p.timestamp();
                    x=p;
                }
            }
        }
        if(x!=null) result=map.get(x);
        return result;
    }

    record pairKey(String key, int timestamp){}
}
