package dto;

import java.util.Map;
import java.util.HashMap;

public class Request {

    private String requestMethod;
    private String path;
    private String protocol;
    private Map<String, String> headers;
    private String body;

    public Request() {
        this.headers = new HashMap<>();
    }

    // getters and setters
    public String getRequestMethod() { return requestMethod; }
    public void setRequestMethod(String requestMethod) { this.requestMethod = requestMethod; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public String getProtocol() { return protocol; }
    public void setProtocol(String protocol) { this.protocol = protocol; }

    public Map<String, String> getHeaders() { return headers; }
    public void setHeaders(Map<String, String> headers) { this.headers = headers; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    @Override
    public String toString() {
        return "RequestSegregator{" +
                "method='" + requestMethod + '\'' +
                ", path='" + path + '\'' +
                ", protocol='" + protocol + '\'' +
                ", headers=" + headers +
                ", body='" + body + '\'' +
                '}';
    }
}