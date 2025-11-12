
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
	
	private static final String CONTROLADOR = "com.mysql.jdbc.Driver";
	private static final String URL = "jdbc:mysql://localhost:3306/javaprueba";
	private static final String ROOT = "root";
	private static final String PASSWORD = "Jaime2025";
	
	
	static {
		
		try {
			Class.forName(CONTROLADOR);
			
		} catch (Exception e) {
			System.out.println("error al controlador java");
			e.printStackTrace();
		}
	 }
	
	
	public Connection Conectar() {
		
		Connection conexion = null;
		try 
	    {
	        conexion = DriverManager.getConnection(URL,ROOT,PASSWORD);
	        System.out.println("Conexión correcta");
	      
	    } catch (SQLException e) {
	        
	        System.out.println("Error de conexión");
	    }
		
		return conexion;
	}
	
}

