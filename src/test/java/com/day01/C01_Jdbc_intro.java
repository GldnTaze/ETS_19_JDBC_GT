package com.day01;

import com.utilities.ConfigurationReader;

import java.sql.*;

public class C01_Jdbc_intro {
    public static void main(String[] args) throws SQLException {
// postgre url ==> jdbc:postgresql://[Hostname]:[Port]/[database]



        String dbUrl=ConfigurationReader.get("dbUrl");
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

        //run query , get result
        ResultSet resultSet=statement.executeQuery("select * from employees;");

        System.out.println("resultSet = " + resultSet);

        //nex -->pointer i ilk satira indirir ve boolen donuslu
        //satir satir okuma islemi yapilir

        resultSet.next();
        // get information by colum name

        System.out.println("resultSet.getString(\"emlployeeid\") = " + resultSet.getString("employeeid"));
        System.out.println("resultSet.getString(\"firstname\") = " + resultSet.getString("firstname"));
        System.out.println("resultSet.getString(\"lastname\") = " + resultSet.getString("lastname"));
        System.out.println("resultSet.getString(\"email\") = " + resultSet.getString("email"));
        System.out.println("resultSet.getString(\"phonenumber\") = " + resultSet.getString("phonenumber"));
        System.out.println("resultSet.getString(\"jobid\") = " + resultSet.getString("jobid"));
        System.out.println("resultSet.getString(\"salary\") = " + resultSet.getString("salary"));
        System.out.println("resultSet.getString(\"managerid\") = " + resultSet.getString("managerid"));
        System.out.println("resultSet.getString(\"departmentid\") = " + resultSet.getString("departmentid"));
        System.out.println("resultSet.getString(\"locationid\") = " + resultSet.getString("locationid"));
        System.out.println("----------------------------");
        //get information by column index
        System.out.println("employeeid="+  resultSet.getString(1));
        System.out.println("firstname="+  resultSet.getString(2));
        System.out.println("lastname="+  resultSet.getString(3));
        System.out.println("email="+  resultSet.getString(4));
        System.out.println("phonenumber="+  resultSet.getString(5));
        System.out.println("jobid="+  resultSet.getString(6));
        System.out.println("salary="+  resultSet.getString(7));
        System.out.println("managerid="+  resultSet.getString(8));
        System.out.println("departmenid="+  resultSet.getString(9));
        System.out.println("locationid="+  resultSet.getString(10));

        resultSet.next();
        System.out.println("resultSet.getString(\"emeil\") = " + resultSet.getString("email"));
        System.out.println("resultSet.getString(6) = " + resultSet.getString(6));


        //get all the employeeid,firstname,lastname (stars )

        while (resultSet.next()){
            System.out.println("employeeid = " + resultSet.getString("employeeid")+" "
                    +" firstname = "+resultSet.getString("firstname")+" "
                    +" lastname = "+resultSet.getString("lastname"));
        }

        //test bitince db baglantisi kapanir

        resultSet.close();
        statement.close();
        connection.close();



    }
}
