package com.day02;

import com.utilities.ConfigurationReader;
import org.testng.annotations.Test;

import java.sql.*;

public class C05_CRUD_Update {
    String dbUrl= ConfigurationReader.get("dbUrl");
    String dbUsername=ConfigurationReader.get("dbUsername");
    String dbPassword=ConfigurationReader.get("dbPassword");
    @Test
    public void update() throws SQLException {
        System.out.println("-----------DB connection is starting--------");
        Connection connection= DriverManager.getConnection(dbUrl,dbUsername,dbPassword);
        Statement statement= connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_UPDATABLE);
        ResultSet resultSet=statement.executeQuery("select firstname,lastname from jdbctable where firstname='Samet'");

        // güncellemeden önceki hali
        resultSet.next();
        System.out.println("Before update --> firstname : "+resultSet.getString("firstname")+
                ", lastname : "+resultSet.getString("lastname"));

        //güncelleyelim
        int affectedRows = statement.executeUpdate("update jdbctable \n" +
                "\tset lastname=null\n" +
                "\twhere firstname='Samet';");
        System.out.println("affectedRows = " + affectedRows);


        // güncellemeden sonra
        ResultSet afterResultSet=statement.executeQuery("select firstname,lastname from jdbctable where firstname='Samet'");
        afterResultSet.next();
        System.out.println("After update --> firstname : "+afterResultSet.getString("firstname")+
                ", lastname : "+afterResultSet.getString("lastname"));


        System.out.println("----------DB connection is closing------------");
        resultSet.close();
        statement.close();
        connection.close();
    }

}
