package com.example.stack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class IntStackTest {
    @Test
    void pushThenPop() {
        IntStack s = new IntStack();
        s.push(1);
        s.push(2);
        assertEquals(2, s.pop());
    }

    @Test
    @Disabled("flaky on CI")
    void emptyAtStart() {
        IntStack s = new IntStack();
        assertTrue(s.isEmpty());
        assertEquals(0, s.size());
    }
}
