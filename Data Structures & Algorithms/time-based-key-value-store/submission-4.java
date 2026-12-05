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
        if(map.get(key)==null) return "";
        ArrayList<pairValue> arr=map.get(key);

        int l=0;
        int r=arr.size()-1;
        if(arr.get(r).timestamp()>timestamp) return "";

        while(l<=r){
            if(l==r) break;
            int m=(l+r)/2;
            if(m==l) m++;
            if(arr.get(m).timestamp()<=timestamp){
                l=m;
            }
            else{
                r=m-1;
            }
        }
    
        return arr.get(l).value();
    }

    record pairValue(int timestamp, String value){}
}
