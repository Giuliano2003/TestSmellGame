public class JdbcConnectionSource {

    private final String url;
    private String username;
    private String password;

    public JdbcConnectionSource(String url) {
        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("URL must not be null/empty");
        }
        this.url = url;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Object getReadOnlyConnection(String ignored) {
        return new Object();
    }

    public void close() {
    }

    public String getUrl() { return url; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}
