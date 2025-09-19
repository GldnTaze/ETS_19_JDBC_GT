package com.day03;

import com.utilities.ConfigurationReader;
import org.testng.annotations.Test;

import java.sql.*;
import java.util.*;

public class C02_ListOfMapEx {

    String dbUrl= ConfigurationReader.get("dbUrl");
    String dbUsername=ConfigurationReader.get("dbUsername");
    String dbPassword=ConfigurationReader.get("dbPassword");

    @Test
    public void test() throws SQLException {
        Connection connection = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);

        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("select * from employees;");
        DatabaseMetaData databaseMetaData = connection.getMetaData();


        //butun tablo bilgisini icnde tutar

        // bütün tabloyu içinde tutacak olan java objesi
        List<Map<String, Object>> queryData=new ArrayList<>();


        Map<String,Object> row1=new LinkedHashMap<>();
        row1.put("firstname","Eren");
        row1.put("lastname","Çengel");
        row1.put("salary",10000);
        row1.put("jobid","QA");

        Map<String,Object> row2=new LinkedHashMap<>();
        row2.put("firstname","Alperen");
        row2.put("lastname","Çengel");
        row2.put("salary",120000);
        row2.put("jobid","DEV");

        System.out.println("row1 = " + row1);
        System.out.println("row2 = " + row2);
        System.out.println("--------------------------");

        // fill the queryData
        queryData.add(row1);
        queryData.add(row2);

        System.out.println("queryData = " + queryData);


        // how to get data from this list of map
        // list   //map
        Object salary = queryData.get(0).get("salary");
        System.out.println("Eren's salary = " + salary);

        //get Alperen's jobid
        Object jobid = queryData.get(1).get("jobid");
        System.out.println("Alperen's jobid = " + jobid);

        System.out.println("---------------------------------------");
        System.out.println("---------------------------------------");


        // how to fill list of map with data that comes from database dynamically
        List<Map<String,Object>> queryData2=new ArrayList<>();

        /**
         * tablonun veririlerini bir java objesine atmak için bizim sütun isimleri (KEY) olacak kısma ihtiyacımız var
         * bunu da tablonun metadata sından çekebiliriz
         */
        ResultSetMetaData resultSetMetaData=resultSet.getMetaData();   //sutun ısımlerını almak ıcın

        //satır verilerini KEY - Value olarak koaycağımız Map oluşturalım
        Map<String,Object> row1Dyna=new LinkedHashMap<>();
        resultSet.next();

        //dinamik olarak tablodan çekilen veriyi bir map içine atalım
        //row1.put("firstname","Eren");
        //KEY (sütun ismi)                          //Value (hücre verisi)
        row1Dyna.put(resultSetMetaData.getColumnName(1),resultSet.getString(1));    //emlployeeid = 1000
        row1Dyna.put(resultSetMetaData.getColumnName(2),resultSet.getString(2));    // firstname   = Eren
        row1Dyna.put(resultSetMetaData.getColumnName(3),resultSet.getString(3));    // lastname     = Çengel
        row1Dyna.put(resultSetMetaData.getColumnName(4),resultSet.getString(4));    // email        = ecengel

        System.out.println("row1Dyna = " + row1Dyna);
        resultSet.next();

        // 2. satırı dinamik bir şekilde ekleyelim
        Map<String,Object> row2Dyna=new LinkedHashMap<>();
        row2Dyna.put(resultSetMetaData.getColumnName(1),resultSet.getString(1));    //employeeid=1001,
        row2Dyna.put(resultSetMetaData.getColumnName(2),resultSet.getString(2));    //firstname=Alperen,
        row2Dyna.put(resultSetMetaData.getColumnName(3),resultSet.getString(3));    //lastname=Çengel,
        row2Dyna.put(resultSetMetaData.getColumnName(4),resultSet.getString(4));    //email=acengel

        System.out.println("row2Dyna = " + row2Dyna);

        //list of map içine atalım
        queryData2.add(row1Dyna);
        queryData2.add(row2Dyna);

        System.out.println("queryData2 = " + queryData2);

        // how to get data from list of map
        System.out.println("firstname : "+queryData2.get(1).get(resultSetMetaData.getColumnName(2)));   //Alperen
        System.out.println("firstname : "+queryData2.get(1).get("firstname"));   //Alperen


        connection.close();
        statement.close();
        resultSet.close();








    }
}
