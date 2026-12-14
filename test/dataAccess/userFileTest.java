package dataAccess;

import org.junit.Test;
import static org.junit.Assert.*;

public class userFileTest {

    @Test
    public void testPasswordHashCheck() {
        String salt = "c2FsdHNhbHRzYWx0c2FsdA==";
        String hash = userFile.hashPassword("correct horse", salt);

        assertNotEquals("correct horse", hash);
        assertTrue(userFile.checkPassword("correct horse", salt, hash));
        assertFalse(userFile.checkPassword("wrong horse", salt, hash));
    }
}
