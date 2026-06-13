package util;

import dto.Response;

public class ResponseBuilder {

    public static Response ok(String body) {
        Response response = new Response();
        response.setStatusCode(200);
        response.setStatusMessage("OK");
        response.setBody(body);
        return response;
    }

    public static Response notFound() {
        Response response = new Response();
        response.setStatusCode(404);
        response.setStatusMessage("Not Found");
        response.setBody("{\"error\": \"404 not found\"}");
        return response;
    }

    public static Response badRequest(String message) {
        Response response = new Response();
        response.setStatusCode(400);
        response.setStatusMessage("Bad Request");
        response.setBody("{\"error\": \"" + message + "\"}");
        return response;
    }
}