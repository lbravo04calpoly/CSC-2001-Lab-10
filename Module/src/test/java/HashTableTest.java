import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HashTableTest {
    HashTable myTable = new HashTable<Integer, String>(
            new HashNode[] {
                    null,
                    new HashNode<Integer, String>(111, "blah", null),
                    null,
                    new HashNode<Integer, String>(3, "hi", new HashNode<Integer, String>(13, "abc", null)),
                    null,
                    null,
                    null,
                    null,
                    null,
                    null,
            },
            3
    );

    @Test
    void getItemTest1() {
        assertEquals(myTable.getItem(111), "blah");
    }

    @Test
    void getItemTest2() {
        assertEquals(myTable.getItem(3), "hi");
    }

    @Test
    void getItemTest3() {
        assertEquals(myTable.getItem(13), "abc");
    }

    @Test
    void getItemTest4() {
        assertThrows(IllegalArgumentException.class, () -> myTable.getItem(2));
    }

    @Test
    void getItemTest5() {
        assertThrows(IllegalArgumentException.class, () -> myTable.getItem(12));
    }

}