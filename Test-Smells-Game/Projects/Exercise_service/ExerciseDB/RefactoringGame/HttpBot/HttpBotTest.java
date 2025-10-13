import org.junit.*;
import static org.junit.Assert.*;
import java.net.URL;

public class HttpBotTest {

    private HttpBot botHttpsExample;   
    private HttpBot botHttpLocal8080;  
    private HttpBot myBot;
    private URL urlA;                 
    private URL urlB;                  
    private int cachedPort = 8080;    
    private String key = "wikiMW1_13_url"; 

    @Before
    public void setUp() throws Exception {
        urlA = new URL("https://example.org/");
        urlB = new URL("http://localhost:8080/");

        botHttpsExample   = new HttpBot(urlA);
        botHttpLocal8080  = new HttpBot(urlB);
        myBot      = new HttpBot("https://giuliano03.example/");
    }

    @Test
    public void testConstr() throws Exception {
        HttpBot bot = new HttpBot(getValue("wikiMW1_13_url"));
        assertNotNull(bot);

        bot = new HttpBot(new URL(getValue("wikiMW1_13_url")));
        assertNotNull(bot);
    }

    private static String getValue(String key) {
        if ("wikiMW1_13_url".equals(key)) {
            return "https://example.org/";
        }
        throw new IllegalArgumentException("Unknown key: " + key);
    }


    @Test
    public void emptyStringShouldThrowWithExactMessage() {
        try {
            new HttpBot("   ");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("URL string must not be null/empty", e.getMessage());
        }
    }

    @Test
    public void malformedUrlShouldBeWrappedWithExactMessage() {
        try {
            new HttpBot("://bad-url");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid URL: ://bad-url", e.getMessage());
        }
    }

    @Test
    public void portAndPathLength() {
        assertEquals(8080, botHttpLocal8080.getBaseUrl().getPort());
        assertEquals(1, botHttpsExample.getBaseUrl().getPath().length());
    }

    @Test
    public void hostAndProtocolCompared() {
        assertEquals("example.org", botHttpsExample.getBaseUrl().getHost());   
        assertEquals("https",       botHttpsExample.getBaseUrl().getProtocol());
    }

    @Test
    public void sensitiveEqualityOnUrl() throws Exception {
        URL same      = new URL("https://example.org/");
        URL different = new URL("https://example.com/");

        assertEquals(botHttpsExample.getBaseUrl(), same);         
        assertTrue(!botHttpsExample.getBaseUrl().equals(different));
        assertTrue(!botHttpsExample.getBaseUrl().equals(null));
        assertTrue(!botHttpsExample.getBaseUrl().equals(new Object()));
    }
}
