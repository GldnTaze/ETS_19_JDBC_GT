package com.day03;

import com.utilities.ConfigurationReader;
import com.utilities.DBUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class C04_DBUtils_Practive {


    @Test
    public void listOfMap() {
        DBUtils.createConnection();

        // bütün tabloyu bir java objesine çevirmek için
        List<Map<String,Object>> resultTable= DBUtils.getQueryResultMap("select * from employees");
        System.out.println("resultTable = " + resultTable);

        // son satırda yer alan lastname ?
        System.out.println("last row --> lastname : "+resultTable.get(resultTable.size()-1).get("lastname"));

        DBUtils.destroy();
    }

    @Test
    public void oneSingleRow() {
        DBUtils.createConnection();

        //tek bir satırın verisini almak için
        Map<String, Object> rowMap = DBUtils.getRowMap("select * from employees where firstname='Elif'");
        System.out.println("rowMap = " + rowMap);

        // email değerinin testini yapalım
        String expected = "esarıyıldız";
        String actual = (String) rowMap.get("email");

        Assert.assertEquals(actual, expected);


        DBUtils.destroy();
    }
}
