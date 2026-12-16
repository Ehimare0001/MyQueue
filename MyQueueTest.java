
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyQueueTest {

    private MyQueue queue;

    @BeforeEach
    public void setup() {

        queue = new MyQueue(5);
    }

    @Test
    public void testEmptyQueue() {

        assertTrue(queue.isEmpty());
    }

    @Test
    public void testAddingPeople() {
        queue.add("Ada");
        queue.add("Bisi");
        queue.add("Chioma");

        assertEquals(3, queue.size());
    }

    @Test
    public void testFirstPersonLeavesFirst() {
        queue.add("Ada");
        queue.add("Bisi");
        queue.add("Chioma");

        assertEquals("Ada", queue.remove());
        assertEquals("Bisi", queue.peek());
    }

    @Test
    public void testNewPersonJoinsBehind() {
        queue.add("Ada");
        queue.add("Bisi");
        queue.add("Chioma");

        queue.remove();
        queue.add("Dara");

        assertEquals("Bisi", queue.peek());
        assertEquals(3, queue.size());
    }

    @Test
    public void testPeekDoesNotRemove() {
        queue.add("Ada");
        queue.add("Bisi");

        assertEquals("Ada", queue.peek());
        assertEquals(2, queue.size());
    }
}

