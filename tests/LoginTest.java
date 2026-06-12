import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class LoginTest {
    @Test
    public void testCheckUserNameCorrect() {
        Login login = new Login("Edy_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(login.checkUserName());

    }

    @Test
    public void testCheckPasswordComplexityFail() {
        Login login = new Login("Edy_1", "password", "+27838968976");
        assertFalse(login.checkPasswordComplexity());
    }
}
