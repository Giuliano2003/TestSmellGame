import java.net.MalformedURLException;
import java.net.URL;

public class HttpBot {

    private final URL baseUrl;

    public HttpBot(String url) {
        this(toURL(url));
    }

    public HttpBot(URL url) {
        if (url == null) {
            throw new IllegalArgumentException("URL must not be null");
        }
        this.baseUrl = url;
    }

    public URL getBaseUrl() {
        return baseUrl;
    }

    // --- helpers ---
    private static URL toURL(String s) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException("URL string must not be null/empty");
        }
        try {
            return new URL(s);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid URL: " + s, e);
        }
        }
}
