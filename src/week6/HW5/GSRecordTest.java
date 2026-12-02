package week6.HW5;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import week12.HW10.GSRecord;

import static org.junit.jupiter.api.Assertions.*;

class GSRecordTest {

    GSRecord record;

    @BeforeEach
    void setUp() {
        String[] strings = new String[3];
        strings[0] = "image";
        strings[1] = "title";
        strings[2] = "console";
        record = new GSRecord(1, strings, false);
    }

    @AfterEach
    void tearDown() {
        record = null;
    }

    @Test
    void getIdNumber() {
        assertEquals(1, record.getIdNumber());
    }

    @Test
    void getSaleVerify() {
        assertEquals(false, record.getSaleVerify());
    }

    @Test
    void testToString() {
        assertEquals("1;image;title;console;false", record.toString());
    }
}