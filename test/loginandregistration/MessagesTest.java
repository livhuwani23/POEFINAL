package loginandregistration;

import org.junit.*;
import static org.junit.Assert.*;
import java.nio.file.*;
import java.util.List;

public class MessagesTest {

    private Messages messages;

    @Before
    public void setUp() throws Exception {
        messages = new Messages();
        Files.deleteIfExists(Paths.get("messages.json"));
    }

    @After
    public void tearDown() throws Exception {
        Files.deleteIfExists(Paths.get("messages.json"));
    }

    // ============ MESSAGE ID TESTS ============
    @Test
    public void testCheckMessageID_Valid() {
        assertTrue(messages.checkMessageID("MSG1"));
        assertTrue(messages.checkMessageID(""));
        assertTrue(messages.checkMessageID(null));
    }

    @Test
    public void testCheckMessageID_TooLong() {
        assertFalse(messages.checkMessageID("12345678901"));
    }

    // ============ RECIPIENT TESTS ============
    @Test
    public void testCheckRecipientCell_Valid() {
        assertTrue(messages.checkRecipientCell("+27831234567"));
    }

    @Test
    public void testCheckRecipientCell_Invalid() {
        assertFalse(messages.checkRecipientCell("27831234567"));
        assertFalse(messages.checkRecipientCell("+25831234567"));
        assertFalse(messages.checkRecipientCell("+2783123"));
        assertFalse(messages.checkRecipientCell("+278312345678"));
        assertFalse(messages.checkRecipientCell(""));
        assertFalse(messages.checkRecipientCell(null));
    }

    // ============ HASH TESTS ============
    @Test
    public void testCreateMessageHash_Valid() {
        String hash = messages.createMessageHash("Hello");
        assertNotNull(hash);
        assertEquals(64, hash.length());
    }

    @Test
    public void testCreateMessageHash_NullAndEmpty() {
        String hash1 = messages.createMessageHash("");
        String hash2 = messages.createMessageHash(null);
        assertNotNull(hash1);
        assertNotNull(hash2);
        assertEquals(64, hash1.length());
        assertEquals(64, hash2.length());
    }

    @Test
    public void testCreateMessageHash_Consistency() {
        String h1 = messages.createMessageHash("Same text");
        String h2 = messages.createMessageHash("Same text");
        assertEquals(h1, h2);
    }

    @Test
    public void testCreateMessageHash_DifferentMessages() {
        String h1 = messages.createMessageHash("Msg1");
        String h2 = messages.createMessageHash("Msg2");
        assertNotEquals(h1, h2);
    }

    // ============ STORE TESTS ============
    @Test
    public void testStoreMessage_Valid() {
        boolean result = messages.storeMessage("MSG1", "+27831234567", "Hello");
        assertTrue(result);
        List<Messages.MessageData> list = messages.getMessages();
        assertEquals(1, list.size());
        assertTrue(Files.exists(Paths.get("messages.json")));
    }

    @Test
    public void testStoreMessage_Invalid() {
        boolean result = messages.storeMessage("TooLongIDHere", "0831234567", "Hello");
        assertFalse(result);
    }

    // ============ TOTAL COUNT TEST ============
    @Test
    public void testReturnTotalMessages_InitialZero() {
        assertEquals(0, messages.returnTotalMessages());
    }

    // ============ MESSAGE DATA CLASS ============
    @Test
    public void testMessageDataConstructor() {
        Messages.MessageData data = new Messages.MessageData("ID1", "+27831234567", "abc123");
        assertEquals("ID1", data.messageId);
        assertEquals("+27831234567", data.recipientCell);
        assertEquals("abc123", data.hash);
    }
}
