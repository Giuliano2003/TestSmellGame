import org.junit.Test;
import static org.junit.Assert.*;

public class JdbcConnectionSourceTest {

    @Test
    public void testGetConnectionUserPassSetters() throws Exception {
        String username = "user";
        String password = "_secret";
        String url = "jdbc:h2:mem:ormlite-up;USER=" + username + ";PASSWORD=" + password;

        JdbcConnectionSource sds = new JdbcConnectionSource(url);
        sds.setUsername(username);
        sds.setPassword(password);

        assertNotNull(sds.getReadOnlyConnection(null));
        sds.close();
    }
}
