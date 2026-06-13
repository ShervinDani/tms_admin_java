import dao.DatabaseConnection;
import dto.Request;
import dto.Response;
import jdk.jshell.execution.Util;
import router.RouterClass;
import util.RequestBuilder;
import util.ResponseBuilder;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    private static final int PORT = 4040;
    public static void main(String[] args) {
        RequestBuilder requestSegregator = new RequestBuilder();
        RouterClass routerClass = new RouterClass();
        try(ServerSocket serverSocket = new ServerSocket(PORT)) {
            LOGGER.log(Level.INFO,"Connected to PORT:{0}", PORT);
            while(true){
                Socket client = serverSocket.accept();
                LOGGER.log(Level.INFO,"Detected Request from: {0}", client.getInetAddress());
                System.out.println("Socket Hash: " + client.hashCode());
                Request request = requestSegregator.setRequest(new BufferedReader(new InputStreamReader(client.getInputStream())));
                if (request != null) {
                    LOGGER.log(Level.INFO, "Inside Non Null Check");
                    Response response = ResponseBuilder.ok(routerClass.routeToController(request));
                }
                // Send a response
                PrintWriter out = new PrintWriter(client.getOutputStream());
                out.println("HTTP/1.1 500 OK");
                out.println("Content-Type: application/json");
                out.println("");
                out.println("{\"message\": \"Hello from your Java server!\"}");
                out.flush();
                client.close();
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}