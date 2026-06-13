package service;

import dao.AdminDB;
import dto.Request;
import dto.Response;

import java.util.Arrays;

public class AdminService {

    AdminDB adminDB = new AdminDB();

    public String addAdmin(Request request) {
        String body = request.getBody();
        String modifiedBody = body.replace("{","").replace("}","").replace("\"","");
        String[] keyValue = modifiedBody.split(",");
        System.out.println(Arrays.toString(keyValue));
        System.out.println("Hello");
        return null;
    }

}
