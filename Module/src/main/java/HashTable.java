public class HashTable<K, V> implements MyMap<K, V> {
  private HashNode<K, V>[] table;
  private int size;

  public HashTable(HashNode<K, V>[] table, int size) {
    this.table = table;
    this.size = size;
  }

  /** retun the hash code for a key */
  private int hash(K key) {
    return Math.abs(key.hashCode());
  }

  /** return an empty hash table */
  @SuppressWarnings("unchecked")
  public static <K, V> HashTable<K, V> emptyTable() {
    return new HashTable<K, V>(new HashNode[10], 0);
  }

  /** double the capacity of the table */
  @SuppressWarnings("unchecked")
  private void doubleSize() {
    HashNode<K, V>[] oldTable = this.table.clone();
    this.table = new HashNode[table.length * 2];
    this.size = 0;
    for (HashNode<K, V> chain : oldTable) {
      if (chain != null) {
        HashNode<K, V> currentNode = chain;
        while (currentNode != null) {
          setItem(currentNode.key(), currentNode.value());
          currentNode = currentNode.rest();
        }
      }
    }
  }

  /** for a given key, return its corresponding value if it exists, if not, error */
  public V getItem(K key) {
    HashNode<K, V> chain = table[hash(key) % table.length];
    V val = findInChain(key, chain);
    if (val == null) {
      throw new IllegalArgumentException("value not found");
    } else {
      return val;
    }
  }

  /** in a chain, return the value for a given key, if not there, error */
  private static <K, V> V findInChain(K key, HashNode<K, V> chain) {
    switch (chain) {
      case null:
        return null;
      case HashNode(K k, V v, HashNode<K, V> r):
        if (key.equals(k)) {
          return v;
        } else {
          return findInChain(key, r);
        }
    }
  }

  /** set the value for a given key */
  public void setItem(K key, V value) {
    if ((double) (size + 1) / table.length > 1) {
      doubleSize();
    }

    int index = hash(key) % table.length;
    table[index] = replaceItem(key, value, table[index]);
  }

  /** replace the value for a given key in a chain. if key isn't in chain, add it to chain */
  private HashNode<K, V> replaceItem(K key, V value, HashNode<K, V> chain) {
    switch (chain) {
      case null:
        this.size++;
        return new HashNode<>(key, value, null);
      case HashNode(K k, V v, HashNode<K, V> rst):
        if (k.equals(key)) {
          return new HashNode<>(key, value, rst);
        } else {
          return new HashNode<>(k, v, replaceItem(key, value, rst));
        }
    }
  }

  /** remove the value for a given key. if key isn't in table, error */
  public V removeItem(K key) {
    int index = hash(key) % table.length;
    RemoveResult<K, V> result = removeItemHelper(key, table[index], null);
    table[index] = result.chain();
    size--;
    return result.value();
  }

  /** remove the value for a given key in a chain. if key not in chain, error */
  private RemoveResult<K, V> removeItemHelper(K key, HashNode<K, V> chain, RemoveResult<K, V> result){
    switch (chain) {
      case null:
        throw new IllegalArgumentException("value not found");
      case HashNode(K k, V v, HashNode<K, V> rst):
        if (k.equals(key)) {
          return new RemoveResult<>(v, rst);
        } else {
          return new RemoveResult<>(null, new HashNode<>(k, v, removeItemHelper(key, rst, null).chain()));
        }
    }
  }

  /** return whether or not a value exists for a given key */
  public boolean contains(K key) {
    HashNode<K, V> chain = table[hash(key) % table.length];
    return findInChain(key, chain) != null;
  }

  /** return size of hash table */
  public int size() {
    return this.size;
  }

  /** return all entries in a hash table as a chain */
  @Override
  public HashNode<K, V> entries() {
    HashNode<K, V> entries = null;
    for (HashNode<K, V> chain : this.table) {
      if (chain != null) {
        HashNode<K, V> currentNode = chain;
        while (currentNode != null) {
          entries = new HashNode<>(currentNode.key(), currentNode.value(), entries);
          currentNode = currentNode.rest();
        }
      }
    }
    return entries;
  }

  static void main() {
    IO.println("asdf".hashCode());
    HashTable myTable = new HashTable<Integer, String>(
            new HashNode[] {
                    null,
                    new HashNode<Integer, String>(111, "blah", null),
                    null,
                    new HashNode<Integer, String>(3, "hi", new HashNode<Integer, String>(13, "abc", null)),
                    new HashNode<Integer, String>(4, "hii", new HashNode<Integer, String>(14, "hiii", new HashNode<Integer, String>(144, "hiiiii", null))),
                    null,
                    null,
                    null,
                    null,
                    null,
            },
            6
    );

    myTable.setItem(2, "a"); // new
    IO.println(myTable.size);
    myTable.setItem(13, "a");// replacement
    IO.println(myTable.size);
    myTable.setItem(14, "no"); // replacement
    IO.println(myTable.size);
    myTable.setItem(9, "ha");
    myTable.setItem(8, "a");
    myTable.setItem(31, "hhh");
    myTable.setItem(20, "h");
    myTable.setItem(19, "hr");
    IO.println(myTable.removeItem(19));
    IO.println(myTable.size);

    IO.println(myTable.contains(2));
    IO.println(myTable.contains(12));
    IO.println(myTable.contains(104));
    IO.println(myTable.contains(19));

    IO.println(myTable.entries());
  }
}
