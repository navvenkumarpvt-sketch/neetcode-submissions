class MyHashMap {
    
    /*
    time : O(1) for all operations and space is (2*10^6)
    private boolean[] boolArr;
    private int[] countArr;

    public MyHashMap() {
        boolArr = new boolean[10000001];
        countArr = new int[10000001];
    }
    
    public void put(int key, int value) {
        boolArr[key] = true;
        countArr[key] = value;
    }
    
    public int get(int key) {
        if(boolArr[key]){
            return countArr[key];
        }
        return -1;
    }
    
    public void remove(int key) {
        boolArr[key] = false;
        countArr[key] = -1;
    }

    */

    private int[] arr;

    public MyHashMap(){
        arr = new int[10000001];
        Arrays.fill(arr, -1);
    }

    public void put(int key, int val){
        arr[key] = val;
    }

    public int get(int key){
        return arr[key];
    }

    public void remove(int key){
        arr[key] = -1;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */