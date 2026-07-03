

public final class GatewayConfig {
    // Static instance - eagerly initialized (thread-safe)
    private static final GatewayConfig instance = new GatewayConfig();
    
    private String apiKey;
    private String baseUrl;
    private int timeout;
    private int maxConnections;
    
    private GatewayConfig() {
        this.apiKey = "";
        this.baseUrl = "http://localhost:8080";
        this.timeout = 30000;
        this.maxConnections = 100;
    }
    
    
    public static GatewayConfig getInstance() {
        return instance;
    }
    
    public String getApiKey() {
        return apiKey;
    }
    
    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }
    
    public String getBaseUrl() {
        return baseUrl;
    }
    
    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }
    
    public int getTimeout() {
        return timeout;
    }
    
    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }
    
    public int getMaxConnections() {
        return maxConnections;
    }
    
    public void setMaxConnections(int maxConnections) {
        this.maxConnections = maxConnections;
    }
}