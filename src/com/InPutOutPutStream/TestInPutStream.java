package com.InPutOutPutStream;

import java.io.FileInputStream;
import java.util.Properties;

public class TestInPutStream {
    public static void main(String[] args) {
        try {
            // Locate the properties file
            FileInputStream fis = new FileInputStream("C:\\Revision.Vishal.properties");

            Properties p = new Properties();
            // Loading properties file using load
            p.load(fis);
            // get data using property
            String About = p.getProperty("About");
            System.out.println("ABout Vishal>>>" + About);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
