package router;

import controller.AdminController;
import dto.Request;
import dto.Response;

public class RouterClass {

    AdminController adminController = new AdminController();

    public String routeToController(Request request){
         return adminController.addAdmin(request);
    }

}
