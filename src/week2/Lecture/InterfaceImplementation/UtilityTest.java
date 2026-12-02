package week2.Lecture.InterfaceImplementation;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class UtilityTest {

    Utility uti;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        uti = new Utility();
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        uti = null;
    }

    @org.junit.jupiter.api.Test
    void sum() {
        assertEquals(9, uti.sum(4, 5));
    }

    @org.junit.jupiter.api.Test
    void min() {
        assertEquals(-5, uti.min(-5, 9));
    }

    @org.junit.jupiter.api.Test
    void max() {
    }

    @org.junit.jupiter.api.Test
    void bitWiseShift() {
    }

    @org.junit.jupiter.api.Test
    void display() {
    }

    @org.junit.jupiter.api.Test
    void getFrequency() {
        assertEquals(0, uti.getFrequency('c', null));
    }

    @org.junit.jupiter.api.Test
    void GetFrequencyType() {
        assertEquals(0, uti.getFrequency('h', "Hello", false));
    }

    @org.junit.jupiter.api.Test
    void concat() {
    }
}
