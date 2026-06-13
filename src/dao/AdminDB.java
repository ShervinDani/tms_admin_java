package dao;

import dao.entity.Admin;
import dao.query.SQLQueries;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AdminDB {
    private static final Logger LOGGER = Logger.getLogger(AdminDB.class.getName());
    public boolean saveAdmin(Admin admin){
        Connection databaseConnection = DatabaseConnection.getConnection();
        try{
            admin.setId(UUID.randomUUID().toString());
            PreparedStatement preparedStatement = databaseConnection.prepareStatement(SQLQueries.ADMIN_INSERT);
            preparedStatement.setString(1, admin.getId());
            preparedStatement.setString(2, admin.getKitchenName());
            preparedStatement.setString(3, admin.getName());
            preparedStatement.setString(4, admin.getEmail());
            preparedStatement.setString(5, admin.getPassword());
            LOGGER.log(Level.INFO, "New Admin Added : {}", admin.toString());
            return preparedStatement.execute();
        } catch (Exception e)
        {
            e.printStackTrace();
        }
        return false;
    }

}
