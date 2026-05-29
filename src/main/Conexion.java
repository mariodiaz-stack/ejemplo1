
package main;

// Imporya DriverManager
// Permite establecer la conexion con la base de datos
import java.sql.DriverManager;

// Importa Connection
// Representa la conexion activa entre Java y MySQL
import java.sql.Connection;

// Importa SQLException
// Permite manejar errores relacionados con la base de datos
import java.sql.SQLException;


// Declaración de la clase Conexion
// Esta clase se encargará de conectar Java con MySQL
public class Conexion {
    
    // Variable que almacena el usuario de MySQL
    // Nuestro gestor tiene el usuario de root
    private static String User = "root";
    
    //Variable que almacena la contraseña del usuario de MySQL
    private static String Password  = "123456789";
    
    /*
    Variable que almacena la URL de conxion a la base de datos
    jdbc:mysql: indica que se usara MySQL
    localhost: indica que MySQL esta en la misma computadora
    3306: es el puerto por defecto de MySQL
    ejemplo1: es el nombre de la base de datos de MySQL
    */
    private static String Url = "jdbc:mysql://localhost:3306/ejemplo1";
    
    /* Método público llamado getConnection
    Devuelve un objeto de tipo Connection
    Este método intenta conectarse a la base de datos
    */ 
    public Connection getConnection(){
        
        // Se declara una variable llamada conx de tipo Connection
        // Se inicia con null porque todavía no existe una conexion
       Connection conx = null;
       
       // bloque try
       // Aqui se coloca el codigo que puede generar un error
       try{
           /*
           DriverManager: intenta establecer la conexion con MySQL
           // Se envian 3 datos:
           Url: direccion de la base de datoa
           User: usuario de MySQL
           Password: contraseña configurada con Workbench
           */
           conx = (Connection)DriverManager.getConnection(Url, User, Password);
           
           // Mensaje si la conexion fue exitosa
           System.out.println("Conexion establecida");
           
           // bloque catch
           // Se ejecuta si ocurre un error al intentar conectarse a MySQL
       }catch(SQLException e){
           // Muestra un mensaje indicando que hubo error en la conexion.
           System.out.println("Error en la conexion");
       }
       
       // Devuelve la conexion 
       // Si la conexion fue exitosa, devuelve el objeto conx
       // Si hubo algun error, devuelve null
       return conx;
    }
    
    
}
