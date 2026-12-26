class MyHashSet {

/*
HashMap approach : time (o(1) for all operations), space (O(n))
private Map<Integer, Integer> hashMap;
    public MyHashSet() {
        hashMap = new HashMap<>();
    }
    
    public void add(int key) {
        if(!hashMap.containsKey(key)){
            hashMap.put(key, 1);
        }
    }
    
    public void remove(int key) {
        if(hashMap.containsKey(key)){
            hashMap.remove(key);
        }
    }
    
    public boolean contains(int key) {
        return hashMap.containsKey(key);
    }
    */

    private boolean[] arr;

    public MyHashSet(){
        arr = new boolean[10000001];
    }

    public void add(int key){
        arr[key] = true;
    }

    public void remove(int key){
        arr[key] = false;
    }

    public boolean contains(int key){
        return arr[key];
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */