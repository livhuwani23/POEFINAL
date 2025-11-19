

import org.junit.Test;
import static org.junit.Assert.*;
import java.io.File;
import java.util.List;
import loginandregistration.ChatDataManager;

public class Part3DataStorageTest {
    
    @Test
    public void testMessageCreation() {
        System.out.println("=== Test 1: Message Creation ===");
        
        // Create a message and verify its properties
        ChatDataManager.Message message = new ChatDataManager.Message(
            "JUnit Test Message", "testSender", "testReceiver");
        
        assertEquals("JUnit Test Message", message.getMessageText());
        assertEquals("testSender", message.getSender());
        assertEquals("testReceiver", message.getReceiver());
        assertTrue(message.isSent());
        assertFalse(message.isReceived());
        assertFalse(message.isRead());
        
        System.out.println("✓ Message creation test PASSED");
    }
    
    @Test
    public void testStoreAndRetrieveMessage() {
        System.out.println("=== Test 2: Store and Retrieve ===");
        
        ChatDataManager dataManager = new ChatDataManager();
        int beforeCount = dataManager.getTotalMessages();
        
        // Store a new message
        ChatDataManager.Message message = new ChatDataManager.Message(
            "Storage Test", "userX", "userY");
        dataManager.storeMessage(message);
        
        int afterCount = dataManager.getTotalMessages();
        
        // Verify count increased by 1
        assertEquals("Message count should increase by 1", beforeCount + 1, afterCount);
        
        // Verify we can retrieve the message
        List<ChatDataManager.Message> messages = dataManager.getMessages();
        assertFalse("Messages list should not be empty", messages.isEmpty());
        
        System.out.println("✓ Store and retrieve test PASSED");
        System.out.println("✓ Before: " + beforeCount + " messages, After: " + afterCount + " messages");
    }
    
    @Test
    public void testMessageStatusUpdates() {
        System.out.println("=== Test 3: Message Status ===");
        
        ChatDataManager.Message message = new ChatDataManager.Message(
            "Status Test", "statusUser1", "statusUser2");
        
        // Test initial status
        assertTrue(message.isSent());
        assertFalse(message.isReceived());
        assertFalse(message.isRead());
        
        // Update status
        message.setReceived(true);
        assertTrue(message.isReceived());
        
        message.setRead(true);
        assertTrue(message.isRead());
        
        System.out.println("✓ Message status test PASSED");
    }
    
    @Test
    public void testAddMultipleMessages() {
        System.out.println("=== Test 4: Multiple Messages ===");
        
        ChatDataManager dataManager = new ChatDataManager();
        int startCount = dataManager.getTotalMessages();
        System.out.println("Starting with " + startCount + " existing messages");
        
        // Add 3 new messages
        dataManager.storeMessage(new ChatDataManager.Message("Message One", "multi1", "multi2"));
        dataManager.storeMessage(new ChatDataManager.Message("Message Two", "multi2", "multi3"));
        dataManager.storeMessage(new ChatDataManager.Message("Message Three", "multi3", "multi1"));
        
        int endCount = dataManager.getTotalMessages();
        int expectedCount = startCount + 3;
        
        assertEquals("Should have " + expectedCount + " messages (started with " + startCount + " + 3 new)", 
                     expectedCount, endCount);
        
        System.out.println("✓ Multiple messages test PASSED");
        System.out.println("✓ Expected: " + expectedCount + ", Actual: " + endCount);
    }
    
    @Test
    public void testReportGeneration() {
        System.out.println("=== Test 5: Report Generation ===");
        
        // Clean any existing report
        File reportFile = new File("chat_report.txt");
        if (reportFile.exists()) {
            reportFile.delete();
        }
        
        ChatDataManager dataManager = new ChatDataManager();
        
        // Generate report (regardless of existing data)
        dataManager.displayTaskReport();
        
        // Verify report was created
        assertTrue("Report file should exist", reportFile.exists());
        assertTrue("Report file should have content", reportFile.length() > 0);
        
        System.out.println("✓ Report generation test PASSED");
        System.out.println("✓ Report file size: " + reportFile.length() + " bytes");
    }
    
    @Test
    public void testMessageStringFormat() {
        System.out.println("=== Test 6: Message Format ===");
        
        ChatDataManager.Message message = new ChatDataManager.Message(
            "Format Test", "formatFrom", "formatTo");
        
        String messageString = message.toString();
        
        assertNotNull(messageString);
        assertTrue(messageString.contains("Format Test"));
        assertTrue(messageString.contains("formatFrom"));
        assertTrue(messageString.contains("formatTo"));
        
        System.out.println("✓ Message format test PASSED");
        System.out.println("✓ Message string: " + messageString);
    }
}