/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.universal.forge.forgebridge.utils;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

/**
 *
 * @author BOLAJI-OGEYINGBO
 */
public class PGDataSource {
     
    private static String rootPath = "";
    private  String  databaseName  = "";
    String appConfigPath = "";
    private static HikariConfig config = null;   //new HikariConfig();
 //   private static HikariConfig config = new HikariConfig("../properties_file_path");
    private static HikariDataSource ds;
    private  static String jdbcUrl = "jdbc:postgresql://localhost:5432/forgebridge?useSSL=false&serverTimezone=UTC";
    private static  String username = "root";
    private static  String password = "admin";
    
    
   /****
    static {
        rootPath = Thread.currentThread().getContextClassLoader().getResource("").getPath();
         String appConfigPath = rootPath + "pg_data_source.properties";
         config = new HikariConfig(appConfigPath);
         System.out.println("appConfigPath:  "+appConfigPath);
    
       // config.setJdbcUrl( jdbcUrl); 
       // config.addDataSourceProperty( "cachePrepStmts" , "true" );
       // config.addDataSourceProperty( "prepStmtCacheSize" , "250" );
       // config.addDataSourceProperty( "prepStmtCacheSqlLimit" , "2048" );
       // config.addDataSourceProperty( "idleTimeout " , "30000" );
       // config.addDataSourceProperty( "maxLifeTime" , "30000" );
        ds = new HikariDataSource( config );
          
    }
   ***/
     
    
   private  static  PGDataSource   dataSourcex; 
   
   
    public static PGDataSource getInstance()
    {
        if (dataSourcex == null)
        {
            synchronized (PGDataSource.class)
            { 
                dataSourcex = new PGDataSource();
            } 
        }
        return   dataSourcex;
    }
    
    
        
    public static PGDataSource getInstance(String  inDatabaseName)
    {
        if (dataSourcex == null)
        {
            synchronized (PGDataSource.class)
            { 
                dataSourcex = new PGDataSource(inDatabaseName);
            } 
        }
        return   dataSourcex;
    }
   
    
    
    private PGDataSource() {
        Properties  prop  =  new Properties();
        String  databaseUrl  =  null;
        try{
                rootPath = Thread.currentThread().getContextClassLoader().getResource("").getPath();
               String appConfigPath = rootPath + "pg_data_source.properties";
               System.out.println("Root Path = "+rootPath);
               
               try (InputStream input = new FileInputStream(appConfigPath)) {
                    prop.load(input);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }              
              databaseUrl = prop.getProperty("jdbcUrl");
               config = new HikariConfig(appConfigPath);
               System.out.println("appConfigPath:  "+appConfigPath);

                 config.setJdbcUrl( databaseUrl); 
               config.setUsername("postgres" );
               config.setPassword("admin" );
               config.addDataSourceProperty( "prepStmtCacheSize" , "250" );
               config.addDataSourceProperty( "cachePrepStmts" , "true" );
               config.addDataSourceProperty( "prepStmtCacheSize" , "250" );
               config.addDataSourceProperty( "prepStmtCacheSqlLimit" , "2048" );
               config.addDataSourceProperty( "idleTimeout " , "30000" );
               config.addDataSourceProperty( "maxLifeTime" , "30000" );
              ds = new HikariDataSource( config );
        }catch(Exception ex){  ex.printStackTrace();   }
    }
    
    
    private PGDataSource(String  inDatabaseName) {
        
        jdbcUrl = "jdbc:postgresql://localhost:5432/"+inDatabaseName+"?username=postgres&password=admin";
        
         config =  new HikariConfig();
         config.setJdbcUrl( jdbcUrl); 
         config.setUsername("postgres" );
         config.setPassword("admin" );
         config.addDataSourceProperty( "prepStmtCacheSize" , "250" );
         config.addDataSourceProperty( "cachePrepStmts" , "true" );
         config.addDataSourceProperty( "prepStmtCacheSize" , "250" );
         config.addDataSourceProperty( "prepStmtCacheSqlLimit" , "2048" );
         config.addDataSourceProperty( "idleTimeout " , "30000" );
         config.addDataSourceProperty( "maxLifeTime" , "30000" );
        ds = new HikariDataSource( config );
    }
    

    public static Connection getConnection() throws SQLException {
        return ds.getConnection();
    }
    
    
    public   Connection getConnect() throws SQLException {
        return ds.getConnection();
    }
    
    
}
