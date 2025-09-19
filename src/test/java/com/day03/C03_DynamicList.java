package com.day03;

import com.utilities.ConfigurationReader;
import org.testng.annotations.Test;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class C03_DynamicList {
    String dbUrl= ConfigurationReader.get("dbUrl");
    String dbUsername=ConfigurationReader.get("dbUsername");
    String dbPassword=ConfigurationReader.get("dbPassword");

    @Test
    public void test() throws SQLException {
        Connection connection = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("select firstname, lastname, salary, jobid from employees;");

        ResultSetMetaData metaData = resultSet.getMetaData();    // sütun isimleri (KEY) içn gerekli

        List<Map<String, Object>> queryData = new ArrayList<>();   // bütün veriyi tutmak için

        int columnCount = metaData.getColumnCount();            // bir satırda bu işlemin kaç kere yapılacağını belirlemek için


        while (resultSet.next()) {
            Map<String, Object> row = new LinkedHashMap<>();        // her bir satırın verilerini koyacağı yer
            for (int i = 1; i <= columnCount; i++) {

                // KEY (sütun ismi)         // VALUE (hücre verisi)
                row.put(metaData.getColumnName(i), resultSet.getString(i));
            }
            queryData.add(row);                                 // satır verisini list e ekler
        }

        System.out.println("queryData = " + queryData);


        connection.close();
        statement.close();
        resultSet.close();
    }
}
