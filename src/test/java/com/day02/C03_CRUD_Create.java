package com.day02;

import com.utilities.ConfigurationReader;
import org.testng.annotations.Test;

import java.sql.*;

public class C03_CRUD_Create {
    String dbUrl= ConfigurationReader.get("dbUrl");
    String dbUsername=ConfigurationReader.get("dbUsername");
    String dbPassword=ConfigurationReader.get("dbPassword");

    @Test
    public void createWithCreate() throws SQLException {
        System.out.println("-----------DB connection is starting--------");
        Connection connection= DriverManager.getConnection(dbUrl,dbUsername,dbPassword);

        Statement statement= connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_UPDATABLE);    // tabloda değişiklik yapmaya izin verir

        statement.executeUpdate("create table jdbcTable(\n" +
                "\tid int primary key,\n" +
                "\tfirstname varchar(20),\n" +
                "\tlastname varchar(20));");

        ResultSet resultSet = statement.executeQuery("select * from jdbctable");
        System.out.println("first column    = " + resultSet.getMetaData().getColumnName(1));
        System.out.println("second column   = " + resultSet.getMetaData().getColumnName(2));
        System.out.println("third column    = " + resultSet.getMetaData().getColumnName(3));


        System.out.println("----------DB connection is closing------------");

        resultSet.close();
        statement.close();
        connection.close();
    }

    @Test
    public void createWithInsert() throws SQLException {
        System.out.println("-----------DB connection is starting--------");
        Connection connection= DriverManager.getConnection(dbUrl,dbUsername,dbPassword);
        Statement statement= connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);

        //tabloya veri ekleme
        int affectedRows = statement.executeUpdate("insert into jdbctable values (1,'Samet','Emsen');");
        System.out.println("affectedRows = " + affectedRows);

        statement.executeUpdate("insert into jdbctable values (2,'Suleyman','Suleyman');");
        statement.executeUpdate("insert into jdbctable values (3,'Selda','Gehrmann');");
        statement.executeUpdate("insert into jdbctable values (4,'Tulay','Dag');");
        statement.executeUpdate("insert into jdbctable values (5,'Gulden','Tazeoglu');");
        statement.executeUpdate("insert into jdbctable values (6,'Irem','Yokus');");
        statement.executeUpdate("insert into jdbctable values (7,'Ayse','Iren');");
        statement.executeUpdate("insert into jdbctable values (8,'Alper','Savcı');");


        System.out.println("----------DB connection is closing------------");

        statement.close();
        connection.close();
    }
}
