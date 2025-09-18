package com.day01;

import com.utilities.ConfigurationReader;

import java.sql.*;

public class C02_jdbc_practice {
    public static void main(String[] args) throws SQLException {

        String dbUrl= ConfigurationReader.get("dbUrl");
        String dbUsername=ConfigurationReader.get("dbUsername");
        String dbPassword=ConfigurationReader.get("dbPassword");

        //create connection to DB
        Connection connection= DriverManager.getConnection(dbUrl,dbUsername,dbPassword);

        //baglantiyi knt edelim

        System.out.println("database name is : " + connection.getMetaData().getDatabaseProductName());

        //create statement
        Statement statement=connection.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE, //degisikliklere acik degil
                ResultSet.CONCUR_READ_ONLY                  //sadece data okuma yetkisi
        );
        ResultSet resultSet = statement.executeQuery("select * from  locations");


        // get locationid, streetAddress, postcode of first row from locations table
        //-->>1.yol
//           resultSet.next();
//        System.out.println("locationid = " + resultSet.getString(1));
//        System.out.println("streetAddress" + resultSet.getString(2));
//        System.out.println("postcode = " + resultSet.getString(3));


//        2.-->>cozum
//        while (resultSet.next()) {
//            System.out.println("locationid = " + resultSet.getString(1));
//            System.out.println("streetAddress = " + resultSet.getString(2));
//            System.out.println("postcode = " + resultSet.getString(3));
//            break; // sadece ilk satırı aldıktan sonra çık
//        }

        if (resultSet.next()) {
            System.out.println("locationid = " + resultSet.getString(1));
            System.out.println("streetAddress = " + resultSet.getString(2));
            System.out.println("postcode = " + resultSet.getString(3));
        }

        System.out.println("--------------2.soru----------------------");

        // get locationid, streetAddress, city (2nd row)
        resultSet.next();
        System.out.println("locationid= " + resultSet.getString(1));
        System.out.println("streetAddres = " + resultSet.getString(2));
        System.out.println("city = " + resultSet.getString(4));


        // get all info from 3rd row
        System.out.println("-------------3. soru-----------");
        while (resultSet.next()) {
            System.out.println("locationid = " + resultSet.getString(1));
            System.out.println("streetAddress = " + resultSet.getString(2));
            System.out.println("postcode = " + resultSet.getString(3));
            System.out.println("city = " + resultSet.getString(4));
            System.out.println("region= " + resultSet.getString(5));
            System.out.println("country = " + resultSet.getString(6));
            break;
        }



        // get all info from all rows (start from 4th row)
        System.out.println("---------------4.soru-------------");
        while (resultSet.next()) {
            System.out.println("locationid = " + resultSet.getString(1));
            System.out.println("streetAddress = " + resultSet.getString(2));
            System.out.println("postcode = " + resultSet.getString(3));
            System.out.println("city = " + resultSet.getString(4));
            System.out.println("region= " + resultSet.getString(5));
            System.out.println("country = " + resultSet.getString(6));

        }

    }
}
