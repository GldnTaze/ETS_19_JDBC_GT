package com.day02;

import com.utilities.ConfigurationReader;
import org.testng.annotations.Test;

import java.sql.*;

public class C02_CrudPractice {
    String dbUrl= ConfigurationReader.get("dbUrl");
    String dbUsername=ConfigurationReader.get("dbUsername");
    String dbPassword=ConfigurationReader.get("dbPassword");

    @Test
    public void failDelete() throws SQLException {
        System.out.println("-----------DB connection is starting--------");
        Connection connection= DriverManager.getConnection(dbUrl,dbUsername,dbPassword);
        Statement statement= connection.createStatement();
        ResultSet resultSet=statement.executeQuery("select * from employees;");
        resultSet.next();

        resultSet.deleteRow();      //org.postgresql.util.PSQLException: ResultSets with concurrency CONCUR_READ_ONLY cannot be updated.




        System.out.println("----------DB connection is closing------------");
        resultSet.close();
        statement.close();
        connection.close();
    }

    String query="create table jdbcTable(\n" +
            "\tid int primary key,\n" +
            "\tfirstname varchar(20),\n" +
            "\tlastname varchar(20));";

    @Test
    public void failToCreate() throws SQLException {
        System.out.println("-----------DB connection is starting--------");
        Connection connection= DriverManager.getConnection(dbUrl,dbUsername,dbPassword);
        Statement statement= connection.createStatement();


        ResultSet resultSet=statement.executeQuery(query);

        // code çalışır ama hata verir. doğrusu için executeUpdate() kullanımalıdır



        System.out.println("----------DB connection is closing------------");
        resultSet.close();
        statement.close();
        connection.close();
    }
}
