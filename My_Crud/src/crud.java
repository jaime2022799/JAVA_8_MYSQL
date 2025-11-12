import java.sql.Connection;
import java.sql.ResultSet;
import java.util.*;
import java.sql.Statement;

public class crud {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Conexion conexion = new Conexion();
		
		Connection cn = null;
		Statement stm = null;
		
		
		try {
			cn = conexion.Conectar();
			stm = cn.createStatement();
			
			String query =  "CREATE TABLE IF NOT EXISTS CLIENTES (id INT NOT NULL AUTO_INCREMENT, name VARCHAR(225), email VARCHAR(225), PRIMARY KEY (id))";
			stm.executeUpdate(query);
			
			Scanner scan = new Scanner(System.in);
			
			System.out.println("1) AGREGAR cliente");
			System.out.println("2) lISTAR cliente");
			System.out.println("3) ACTUALIZAR cliente");
			System.out.println("4) ELIMINAR cliente");
			
			System.out.println(" elegir opcion: ");
			
			String Choise = scan.nextLine();
			
			switch (Choise) {
				case "1":
					//agregar_cliente
					System.out.println("ingrese su nombre: ");
					String name = scan.nextLine();
							
					System.out.println("ingrese su email: ");
					String email = scan.nextLine();
					
					System.out.println("Cliente agregado correctamente: ");
					
					query = "INSERT INTO CLIENTES (name,email) VALUES ('"+name+"','"+email+"')";
					stm.executeUpdate(query);
					
					break;
					
				case "2":
					//listar_cliente
					System.out.println("elegir cliente id: ");
					int id = scan.nextInt();
					
					query = "SELECT * FROM CLIENTES WHERE id = "+ id;
					
					ResultSet rs = stm.executeQuery(query);
					
					if (rs.next()) {
						System.out.println("ID: "+rs.getInt("id"));
						System.out.println("NAME: "+rs.getString("name"));
						System.out.println("EMAIL: "+rs.getString("email"));
					}else {
						System.out.println("cliente no encontrado");
					}
					
					break;
				case "4":
					System.out.println("elegir cliente id: ");
					id = scan.nextInt();
					
					query = "DELETE FROM CLIENTES WHERE ID = "+ id;
					
					int Result2 = stm.executeUpdate(query);
					
					if (Result2 > 0) {
						System.out.println("cliente eliminado correctamente!");
					}else {
						System.out.println("cliente no encontrado");
					}
					
					break;
					
				case "3":{
					
					
					System.out.println("elegir cliente id: ");
					id = scan.nextInt();
					
					scan.nextLine();
					
					System.out.println("ingrese su nuevo nombre: ");
					
					name = scan.nextLine();
					
					
					System.out.println("ingrese su nuevo email: ");
					
					email = scan.nextLine();
					
					query = "UPDATE CLIENTES SET NAME = '"+name+"', EMAIL = '"+email+"' WHERE ID = "+ id;
					
					int Result = stm.executeUpdate(query);
					
					if (Result > 0) {
						System.out.println("cliente actualizado correctamente!");
					}else {
						System.out.println("cliente no encontrado");
					}
					break;
				
				}
				
				
			}


			
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		
	}
	
}


