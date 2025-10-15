package Login;

import loginandregistration.Login;
import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {

    @Test
    public void testCheckUserName_Valid() {
        Login login = new Login("John", "Doe");
        assertTrue(login.checkUserName("jo_n"));
    }

    @Test
    public void testCheckUserName_Invalid() {
        Login login = new Login("John", "Doe");
        assertFalse(login.checkUserName("johnny"));
    }

    @Test
    public void testCheckPasswordComplexity_Valid() {
        Login login = new Login("John", "Doe");
        assertTrue(login.checkPasswordComplexity("StrongP@ss1"));
    }

    @Test
    public void testCheckPasswordComplexity_Invalid() {
        Login login = new Login("John", "Doe");
        assertFalse(login.checkPasswordComplexity("weakpass"));
    }

    @Test
    public void testRegisterUser_Success() {
        Login login = new Login("Jane", "Smith");
        String result = login.registerUser("js_m", "Password1!", "+27821234567");
        assertTrue(result.contains("User registered successfully!"));
    }

    @Test
    public void testReturnLoginStatus_Success() {
        Login login = new Login("Jane", "Smith");
        login.registerUser("js_m", "Password1!", "+27821234567");
        String status = login.returnLoginStatus("js_m", "Password1!");
        assertTrue(status.contains("Welcome Jane Smith"));
    }
}
