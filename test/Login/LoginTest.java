package Login;

import loginandregistration.Login;
import org.junit.jupiter.api.Test;

public class LoginTest {
    
    @Test
    public void testCheckUserName_CorrectlyFormatted() {
        Login login = new Login("John", "Doe");
        assertTrue("Username with underscore and ≤5 chars should be valid", 
                   login.checkUserName("kyl_1"));
    }
    
    @Test
    public void testCheckUserName_NoUnderscore() {
        Login login = new Login("John", "Doe");
        assertFalse("Username without underscore should be invalid", 
                    login.checkUserName("kyle1"));
    }
    
    @Test
    public void testCheckUserName_TooLong() {
        Login login = new Login("John", "Doe");
        assertFalse("Username longer than 5 chars should be invalid", 
                    login.checkUserName("kyle_123"));
    }
    
    // Add more tests as needed...

    private void assertTrue(String username_with_underscore_and_5_chars_shou, boolean checkUserName) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertFalse(String username_without_underscore_should_be_inv, boolean checkUserName) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}