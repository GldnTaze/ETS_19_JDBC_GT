package com.day03;

import com.utilities.ConfigurationReader;
import org.testng.annotations.Test;

import java.sql.*;

public class C01_Metadata {

    String dbUrl= ConfigurationReader.get("dbUrl");
    String dbUsername=ConfigurationReader.get("dbUsername");
    String dbPassword=ConfigurationReader.get("dbPassword");

    @Test
    public void test() throws SQLException {
        Connection connection = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);

        Statement statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY);
        ResultSet resultSet = statement.executeQuery("select * from employees;");

        //kullandigimiz mevcut databesin ust bilgileri almak icin
        DatabaseMetaData databaseMetaData= connection.getMetaData();
        System.out.println("databaseMetaData.getDatabaseProductName() = " + databaseMetaData.getDatabaseProductName());
        System.out.println("databaseMetaData.getDriverVersion() = " + databaseMetaData.getDriverVersion());
        System.out.println("databaseMetaData.getUserName() = " + databaseMetaData.getUserName());
        System.out.println("databaseMetaData.getDatabaseProductVersion() = " + databaseMetaData.getDatabaseProductVersion());
        System.out.println("databaseMetaData.getCatalogTerm() = " + databaseMetaData.getCatalogTerm());
        System.out.println("databaseMetaData.getURL() = " + databaseMetaData.getURL());

        //ilhili tabloya ait metadatalar icin
        ResultSetMetaData metaData = resultSet.getMetaData();

        //kac tane sutunu bulmak icin
        int columnCount = metaData.getColumnCount();
        System.out.println("columnCount = " + columnCount);

        //ilk sutun ismi
        String firstColumname = metaData.getColumnName(1);
        System.out.println("firstColumname = " + firstColumname);
        String secondClumName = metaData.getColumnName(2);
        System.out.println("secondClumName = " + secondClumName);

        //butun sutun isimlerini yazdiriniz

        for (int i = 1; i <=columnCount ; i++) {
            System.out.println(i+" colum name ="+metaData.getColumnName(i));}
        connection.close();
        statement.close();
        resultSet.close();


        }
}

