/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Oscar Josue
 */

public class DAO {
    
    Connection conn;

public DAO(String dbName){
    
    try{
        
        String Driver = "com.mysql.cj.jdbc.Driver";
        System.out.println("=> Se Cargo El Driver Correctamente");
        
        Class.forName(Driver);
        System.out.println("=> Driver Correctamente");
        
        String url = "jdbc:mysql://localhost/"+ dbName;
        String user = "root";
        String Password = "";
        
        System.out.println("=> Conectando a la BD DE EXAMEN");
       
        conn = DriverManager.getConnection(url, user, Password);
        
        System.out.println("=> Conectando a la BD DE EXAMEN");
        
    }catch(Exception e){
        
        System.out.println("Error al conectar con la bd: " + e .toString());
        
    }
    
}
    
public Connection getConn(){
    return conn;
}

}
