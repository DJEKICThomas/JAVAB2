package authentication;

import org.model.authentication.AuthenticatorProperties;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuthenticatorPropertiesTest {

    @Test
    void testAuthenticateSuccess() {
        AuthenticatorProperties auth = new AuthenticatorProperties();
        assertTrue(auth.authenticate("thomas", "djekic"));
    }

    @Test
    void testAuthenticateFailure() {
        AuthenticatorProperties auth = new AuthenticatorProperties();
        assertFalse(auth.authenticate("invalidUser", "anyPassword"));
        assertFalse(auth.authenticate("validUser", "wrongPassword"));
    }
}
