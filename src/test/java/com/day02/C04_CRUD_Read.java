package com.day02;

import com.utilities.ConfigurationReader;
import org.testng.annotations.Test;

import java.sql.*;

public class C04_CRUD_Read {
    String dbUrl= ConfigurationReader.get("dbUrl");
    String dbUsername=ConfigurationReader.get("dbUsername");
    String dbPassword=ConfigurationReader.get("dbPassword");


    @Test
    public void read() throws SQLException {
        System.out.println("-----------DB connection is starting--------");
        Connection connection= DriverManager.getConnection(dbUrl,dbUsername,dbPassword);
        Statement statement= connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
        ResultSet resultSet=statement.executeQuery("select * from jdbctable");

        resultSet.next();
        System.out.println("firstname value = " + resultSet.getString("firstname"));
        resultSet.absolute(5);
        System.out.println("firstname value = " + resultSet.getString("firstname"));
        resultSet.last();
        System.out.println("firstname value = " + resultSet.getString("firstname"));



        System.out.println("----------DB connection is closing------------");
        resultSet.close();
        statement.close();
        connection.close();
    }
}
