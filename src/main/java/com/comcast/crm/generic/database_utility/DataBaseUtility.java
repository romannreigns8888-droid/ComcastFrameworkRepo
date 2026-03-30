package com.comcast.crm.generic.database_utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class DataBaseUtility {
    //declare connection object global area because we can close DB conn in another block outside local area & use try catch block;
    //if connection not happened means we should handle that exceptions so

    //Method -1
    Connection con;
    public void getDBconnection(String url , String username , String password) throws SQLException {
    //1st get driver from Mysql(driver object)
       try {
    	      Driver driver = new Driver();
              DriverManager.registerDriver(driver);   //registeration of  driver ..or load DB
        con = DriverManager.getConnection(url, username, password); //conection obj should come from "java.sql.SQLException" this package
       }
       catch(Exception e){      }
   }
    
 //                         [OR]
    //in all test case /test script if we are useing only one data base insted of passing( url,un,pswd)all time just hard code it here 
    //getDBconnection() :-OverLoaded method we can use anyone among this two
         public void getDBconnection() {
             try {
                 Driver driver=new Driver();
                 DriverManager.registerDriver(driver);
                 
                 con= DriverManager.getConnection("jdbc:mysql:/localhost:3306/projects", "root", "root");
             }catch(Exception e) {   }
       }
 //Method:-2 close connection
           public void closeDBconnection() throws SQLException {
               try {
                      con.close(); //no arguments required because connection object is declared in global area so  i can access this to close 
               }catch(Exception e) {   }
           }

        //methods for execution of Select query and non-select query (this is used by test script developer while excecuting querys in scripts)
           
 //Method-3(Select Query) //always keep program inside try catch block if u are writing on DB(if it not execute try&catch handle exception)
           public ResultSet executeSelectQuery(String query) throws Throwable {
                  ResultSet result=null;
               try {
                          Statement stat = con.createStatement();
                          result = stat.executeQuery(query);
              }
               catch(Exception e){  }
               
                    return result;//keep it in global area;
         }
 //Method 4 (execute non select query)
           public int executeNonSelectQuery(String query) {
                  int result=0;
               try {
                       Statement stat = con.createStatement();
                       result=stat.executeUpdate(query);
                   }
               catch(Exception e) { }
              
               return result;
               
         }
           
 }