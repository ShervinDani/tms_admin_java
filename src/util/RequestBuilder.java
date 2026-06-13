package util;

import dto.Request;

import java.io.BufferedReader;

public class RequestBuilder {

    public Request setRequest(BufferedReader bufferedReader){
        try{
            // request line → "POST /hello HTTP/1.1"
            String requestLine = bufferedReader.readLine();
            if(requestLine == null || requestLine.trim().isEmpty()){
                System.out.println("Request is null");
                return null;
            }
            String[] parts = requestLine.split(" ");

            Request request = new Request();
            request.setRequestMethod(parts[0]);   // POST
            request.setPath(parts[1]);            // /hello
            request.setProtocol(parts[2]);        // HTTP/1.1

            // headers
            int contentLength = 0;
            String readLine;
            while ((readLine = bufferedReader.readLine()) != null && !readLine.isEmpty()) {
                String[] header = readLine.split(": ", 2);
                request.getHeaders().put(header[0], header[1]);
                if (header[0].equals("Content-Length")) {
                    contentLength = Integer.parseInt(header[1].trim());
                }
            }

            // body
            if (contentLength > 0) {
                char[] body = new char[contentLength];
                bufferedReader.read(body, 0, contentLength);
                request.setBody(new String(body));
            }

            System.out.println(request);
            return request;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

}
