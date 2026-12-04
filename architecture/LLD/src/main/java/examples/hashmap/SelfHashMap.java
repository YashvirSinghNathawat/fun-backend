package examples.hashmap;


/*
1. HashMap with custom size based on next power of 2.
*/
public class SelfHashMap<K,V> {
    private static final int INITIAL_SIZE = 1 << 4;
    private static final int MAX_SIZE = 1 << 30;

    private Entry<K,V>[] hashTable;

    SelfHashMap() {
        hashTable = new Entry[INITIAL_SIZE];
    }

    SelfHashMap(int capacity) {
        int tableSize = tableSizeFor(capacity);
        System.err.println("HashTable Created of size " + tableSize);
        hashTable = new Entry[tableSize];
    }

    // FIND NEXT POWER OF 2 using Bit Spreading
    private int tableSizeFor(int cap) {
        int n = cap - 1;
        n |= n >> 1;
        n |= n >> 2;
        n |= n >> 4;
        n |= n >> 8;
        n |= n >> 16;
        return (n < 0) ? 1 : (n >= MAX_SIZE) ? MAX_SIZE : n + 1; 
    }

    private int getTableIndex(K key) {
        return key.hashCode() % hashTable.length;
    }

    public void printMap() {
        System.out.println("---------PRINTING-HASHMAP--------------");
        for (int i = 0; i < hashTable.length; i++) {
            Entry node = hashTable[i];
            System.out.print(i + " : ");
            while (node != null) {
                System.out.print(node.value + " ");
                node = node.next;
            }
            System.out.println("");
        }
    }

    public void put(K key, V value) {
        int hash = getTableIndex(key);
        Entry entry = hashTable[hash];
        if (entry == null) {
            hashTable[hash] = new Entry(key,value);
            return;
        } 
        Entry previous = null;
        while (entry != null) {
            if (entry.key == key) {
                entry.value = value;
                return;
            }
            previous = entry;
            entry = entry.next;
        }
        previous.next = new Entry(key, value);
    }

    public V get(K key) {
        int hash = getTableIndex(key);
        Entry entry = hashTable[hash];
        while (entry != null) {
            if (entry.key == key) {
                return (V)entry.value;
            }
            entry = entry.next;
        }
        return null;
    }

    public static void main(String[] args) {
        SelfHashMap<Integer,String> hashMap = new SelfHashMap<>(7);
        hashMap.put(1,"Yashvir");
        hashMap.put(2, "Abhay");
        hashMap.printMap();
        System.out.println("Key 1 : value = " + hashMap.get(1));
        hashMap.put(1, "Yashvir Singh");
        hashMap.printMap();
        System.out.println("Key 1 : value = " + hashMap.get(1));
    }

}
