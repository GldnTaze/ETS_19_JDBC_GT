package com.day02;

import com.utilities.ConfigurationReader;
import org.testng.annotations.Test;

import java.sql.*;

public class C06_CRUD_Delete {
    String dbUrl= ConfigurationReader.get("dbUrl");
    String dbUsername=ConfigurationReader.get("dbUsername");
    String dbPassword=ConfigurationReader.get("dbPassword");


    @Test
    public void delete() throws SQLException {
        System.out.println("-----------DB connection is starting--------");
        Connection connection= DriverManager.getConnection(dbUrl,dbUsername,dbPassword);
        Statement statement= connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_UPDATABLE);
        // statement.executeUpdate("delete from jdbctable where firstname='Samet';");

        ResultSet resultSet=statement.executeQuery("select * from jdbctable");
        resultSet.next();

        resultSet.deleteRow();



        System.out.println("----------DB connection is closing------------");

        statement.close();
        connection.close();
    }

    @Test
    public void drop_truncate() throws SQLException {
        System.out.println("-----------DB connection is starting--------");
        Connection connection= DriverManager.getConnection(dbUrl,dbUsername,dbPassword);
        Statement statement= connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_UPDATABLE);

        statement.executeUpdate("truncate table jdbctable;");

        statement.executeUpdate("drop table jdbctable");



        System.out.println("----------DB connection is closing------------");

        statement.close();
        connection.close();
    }


}
