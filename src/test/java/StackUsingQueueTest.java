import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StackUsingQueueTest {

    @Test
    void emptyStackBehavior() {
        StackADT<Integer> s = new StackUsingQueue<>(5);
        assertTrue(s.isEmpty());
        assertEquals(0, s.size());
        assertNull(s.top());
        assertNull(s.pop());
    }

    @Test
    void lifoOrder() {
        StackADT<Integer> s = new StackUsingQueue<>(10);
        s.push(1);
        s.push(2);
        s.push(3);

        assertEquals(3, s.top());
        assertEquals(3, s.pop());
        assertEquals(2, s.pop());
        assertEquals(1, s.pop());
        assertTrue(s.isEmpty());
        assertNull(s.pop());
    }

    @Test
    void interleavedOps() {
        StackADT<String> s = new StackUsingQueue<>(10);
        s.push("A");
        s.push("B");
        assertEquals("B", s.pop());
        s.push("C");
        assertEquals("C", s.top());
        assertEquals("C", s.pop());
        assertEquals("A", s.pop());
        assertNull(s.pop());
    }

    @Test
    void capacityLimitThrowsOnPushWhenUnderlyingQueueFull() {
        StackADT<Integer> s = new StackUsingQueue<>(2);
        s.push(10);
        s.push(20);
        assertThrows(IllegalStateException.class, () -> s.push(30));
    }
}
