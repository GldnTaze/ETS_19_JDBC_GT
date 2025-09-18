package com.day02;

import com.utilities.ConfigurationReader;
import org.testng.annotations.Test;

import java.sql.*;






    public class C01_Moving_Cursor {
        String dbUrl= ConfigurationReader.get("dbUrl");
        String dbUsername=ConfigurationReader.get("dbUsername");
        String dbPassword=ConfigurationReader.get("dbPassword");


        @Test
        public void test1() throws SQLException {
            Connection connection= DriverManager.getConnection(dbUrl,dbUsername,dbPassword);

            Statement statement= connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,  // tabloda daha esnek dolaşma imkanı sağlar
                    ResultSet.CONCUR_READ_ONLY);
            ResultSet resultSet= statement.executeQuery("select * from employees;");

            // find how many rows that table has
            //first way
            int count=0;
            while (resultSet.next()){
                count++;
            }
            System.out.println("row count = " + count);

            // second way
            resultSet.last();   // en son satıra gider
            int rowCount = resultSet.getRow();
            System.out.println("rowCount = " + rowCount);

            System.out.println("---------------------");
            //how to go to the first row
            resultSet.first();
            int firstRow = resultSet.getRow();
            System.out.println("firstRow = " + firstRow);

            System.out.println("---------------------");
            // how to go to the particular row

            resultSet.absolute(7);
            System.out.println("firstname = " + resultSet.getString("firstname"));

            System.out.println("-----------------------");
            // how to go a particular row from where pointer is
            resultSet.relative(2);  // mevcut satırdan 2 satır ileri gider
            System.out.println("current row = " + resultSet.getRow());
            resultSet.relative(-3); // mevcut satırdan 3 satır geri gider
            System.out.println("current row = " + resultSet.getRow());

            System.out.println("-----------------------");
            resultSet.previous();
            System.out.println("row = " + resultSet.getRow());

            System.out.println("-----------------------");
            resultSet.beforeFirst();    // tablonun sütun adı satırana geri döner
            System.out.println("resultSet.getRow() = " + resultSet.getRow());
            if (resultSet.isBeforeFirst()){
                System.out.println("Pointer başlangıç noktasında");
            }else System.out.println("Pointer tabloda");

            System.out.println("-----------------------");
            resultSet.afterLast();  // tablonun en alt satırdan dışına çıkar
            System.out.println("resultSet.getRow() = " + resultSet.getRow());


            connection.close();
            statement.close();
            resultSet.close();
        }
    }

