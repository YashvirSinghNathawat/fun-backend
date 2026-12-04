package examples.hashmap;

public class Entry<K,V> {
    K key;
    V value;
    Entry next;

    Entry(K k, V v) {
        key = k;
        value = v;
    }
}
