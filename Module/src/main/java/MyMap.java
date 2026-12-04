public interface MyMap<K, V> {
  V getItem(K key);

  void setItem(K key, V value);

  V removeItem(K key);

  boolean contains(K key);

  int size();

  HashNode<K, V> entries();
}
