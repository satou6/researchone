import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=ResearchOne;encrypt=true;trustServerCertificate=true;integratedSecurity=true;";

public static Connection obtenerConexion() throws SQLException {
    return DriverManager.getConnection(URL);
}

}
