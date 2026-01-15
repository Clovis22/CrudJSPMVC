package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

	public static Connection getConexao() {
		
		Connection conexao = null;
		try {
			//Carrega o Driver
			Class.forName("org.postgresql.Driver");
			
			//Diretorio do Banco de Dados
			String url = "jdbc:postgresql://localhost:5432/exemplojspmvc";
			
			//Retorna o Objeto de conexão
			conexao = DriverManager.getConnection(url, "postgres", "2219897913Cs!");
		}catch(SQLException sqlEx) {
			//Registra o erro no log do tomcat
			System.out.println("Erro ao abrir a conexão!");
			throw new RuntimeException("Erro ao abrir a conexão!",sqlEx);
		}catch(Exception ex) {
			System.out.println("Erro ao abrir a conexão!");
			throw new RuntimeException("Erro ao registrar driver do JDBC", ex);
		}
		
		return conexao;
	}
	
}
