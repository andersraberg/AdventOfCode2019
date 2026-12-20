package se.anders_raberg.adventofcode2019;

import org.junit.jupiter.api.*;
import se.anders_raberg.adventofcode2019.utilities.Pair;

import static org.junit.jupiter.api.Assertions.*;

public class PairTest {

    @BeforeAll
    public static void setUpBeforeClass() throws Exception {
    }

    @AfterAll
    public static void tearDownAfterClass() throws Exception {
    }

    @BeforeEach
    public void setUp() throws Exception {
    }

    @AfterEach
    public void tearDown() throws Exception {
    }

    @Test
    public void testPair() {
        Pair<String, Integer> testee = new Pair<>("Hello", 42);
        assertEquals("Hello", testee.first());
        assertEquals((Integer)42, testee.second());
        assertEquals("(Hello, 42)", testee.toString());
        assertTrue(testee.equals(new Pair<>("Hello", 42)));
        assertTrue(testee.equals(testee));
        assertFalse(testee.equals(null));
        assertFalse(testee.equals(0));
    }

}
