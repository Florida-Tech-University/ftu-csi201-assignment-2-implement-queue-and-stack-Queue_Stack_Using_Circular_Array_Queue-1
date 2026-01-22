import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayQueueTest {

    @Test
    void emptyQueueBehavior() {
        QueueADT<Integer> q = new ArrayQueue<>(5);
        assertTrue(q.isEmpty());
        assertEquals(0, q.size());
        assertNull(q.first());
        assertNull(q.dequeue());
    }

    @Test
    void fifoOrder() {
        QueueADT<Integer> q = new ArrayQueue<>(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        assertEquals(10, q.first());
        assertEquals(10, q.dequeue());
        assertEquals(20, q.dequeue());
        assertEquals(30, q.dequeue());
        assertTrue(q.isEmpty());
        assertNull(q.dequeue());
    }

    @Test
    void wrapAroundWorks() {
        ArrayQueue<Integer> q = new ArrayQueue<>(4);

        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);

        assertEquals(1, q.dequeue());
        assertEquals(2, q.dequeue());

        q.enqueue(4);
        q.enqueue(5);

        assertEquals(3, q.dequeue());
        assertEquals(4, q.dequeue());
        assertEquals(5, q.dequeue());
        assertTrue(q.isEmpty());
    }

    @Test
    void fullQueueThrows() {
        QueueADT<Integer> q = new ArrayQueue<>(3);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        assertThrows(IllegalStateException.class, () -> q.enqueue(4));
    }

    @Test
    void sizeTracksCorrectly() {
        QueueADT<String> q = new ArrayQueue<>(3);
        assertEquals(0, q.size());
        q.enqueue("A");
        assertEquals(1, q.size());
        q.enqueue("B");
        assertEquals(2, q.size());
        q.dequeue();
        assertEquals(1, q.size());
        q.dequeue();
        assertEquals(0, q.size());
    }
}
