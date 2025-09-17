/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.hotel_management_system;




import java.sql.*;  

public class conn{
    Connection c;
    Statement s;
    public conn(){  
        try{  
        	Class.forName("com.mysql.cj.jdbc.Driver");  // new driver for MySQL 8+
        	c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelmanagementsystem","root","pass@123");
        	 s = c.createStatement();     
           
        }catch(Exception e){ 
            System.out.println(e);
        }  
    }  
}  

