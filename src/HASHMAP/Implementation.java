package HASHMAP;

import java.util.LinkedList;

public class Implementation {
    static  class MyHashMap<k, v>{
        public static final int DEFAUL_CAPACITY = 4;
        public static final float DEFAULT_LOAD_FACTOR = .75F;
        public class Node{
            k key;
            v value;
            Node(k key, v value){
                this.key = key;
                this.value = value;
            }
        }

        private int n; // the no. of entries in map
        private LinkedList<Node>[] buckets;

        private void initBuckets(int n){
            buckets = new LinkedList[n];
            for (int i = 0;i<buckets.length;i++){
                buckets[i] = new LinkedList<>();
            }
        }
        private int HashFunc(k key){
            int hc = key.hashCode();
            return (Math.abs(hc))%buckets.length;
        }
        private int searchInBucket(LinkedList<Node> ll, k key){
            for (int i = 0;i<ll.size();i++){
                if(ll.get(i).key==key){
                    return i;
                }
            }
            return -1;
        }

        public MyHashMap(){
            initBuckets(DEFAUL_CAPACITY);
        }

        public int capacity(){
            return buckets.length;
        }

        public float loadFactor(){
            return (n*1.0f)/buckets.length;
        }

        private void rehashing(){
            LinkedList<Node>[] old_buckets = buckets;
            initBuckets(old_buckets.length * 2);
            n = 0;
            for (var bucket : old_buckets){
                for (var node : bucket){
                    put(node.key,node.value);
                }
            }
        }

        public  int size(){ // retruns the no. of entries in map
            return n;
        }

        public  void put(k key , v value){ // insert/ update
            int bi = HashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei =  searchInBucket(currBucket,key);
            if(ei == -1){ // key doesn't exit, we have to insert a new node
                Node node = new Node(key,value);
                currBucket.add(node);
                n++;
            } else { // update case
                Node currNode = currBucket.get(ei);
                currNode.value = value;
            }

            if(n >= buckets.length * DEFAULT_LOAD_FACTOR){
                rehashing();
            }

        }

        public v get(k key){
            int bi = HashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket,key);
            if(ei!=-1){ // key exits
                Node currNode = currBucket.get(ei);
                return currNode.value;
            }
                return null; // key doesn't exit
        }

        public v remove(k key){
            int bi = HashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket,key);
            if(ei!=-1){ // key exits
                Node currNode = currBucket.get(ei);
                v val = currNode.value;
                currBucket.remove(ei);
                n--;
                return val;
            }
            return null; // key doesn't exit
        }

    }
    public static void main(String[] args) {
        MyHashMap<String,Integer> mp = new MyHashMap<>();

        // testing put
        mp.put("a",1);
        mp.put("b",2);
        mp.put("c",3);
        mp.put("d",4);
        mp.put("e",14);
        System.out.println("testing size "+ mp.size());
        mp.put("d",40);
        System.out.println("testing size "+ mp.size());

        // testing get
        System.out.println(mp.get("a"));
        System.out.println(mp.get("b"));
        System.out.println(mp.get("c"));
        System.out.println(mp.get("d"));
        System.out.println(mp.get("e"));
        System.out.println(mp.get("shiv")); // null

        // testing remove
        System.out.println(mp.remove("a")); // 1
        System.out.println(mp.remove("a")); // null
        System.out.println("testing size "+ mp.size());
        System.out.println(mp.capacity());
        System.out.println(mp.loadFactor());
    }
}
