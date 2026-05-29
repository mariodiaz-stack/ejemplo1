
package main;


public class Main {


    public static void main(String[] args) {
        
        // Se crea un objeto llamado conectar de la clase conexion
        // Este objeto permitira utilzar los metodos de la clase cnexion
        Conexion conectar = new Conexion();
        
        // Se llama al metodo getConnection();
        // Este metodo intenta establecer la conexion con la base de datos
        conectar.getConnection();
    }
    
}