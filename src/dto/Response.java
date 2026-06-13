package dto;

import java.util.HashMap;
import java.util.Map;

public class Response {

    private int statusCode;
    private String statusMessage;
    private Map<String, String> headers;
    private String body;

    public Response() {
        this.headers = new HashMap<>();
        this.headers.put("Content-Type", "application/json"); // default
    }

    // getters and setters
    public int getStatusCode() { return statusCode; }
    public void setStatusCode(int statusCode) { this.statusCode = statusCode; }

    public String getStatusMessage() { return statusMessage; }
    public void setStatusMessage(String statusMessage) { this.statusMessage = statusMessage; }

    public Map<String, String> getHeaders() { return headers; }
    public void setHeaders(Map<String, String> headers) { this.headers = headers; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

}