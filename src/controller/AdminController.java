package controller;

import dto.Request;
import dto.Response;
import service.AdminService;

public class AdminController {

    private final AdminService adminService = new AdminService();

    public String addAdmin(Request request){
        return adminService.addAdmin(request);
    }

}
