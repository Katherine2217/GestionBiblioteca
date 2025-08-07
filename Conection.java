import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conection {
    public static void main(String[] args) {
        String url = "jdbc:mysql://uupbutohl1nkok3y:PteJ5yon3WRDjzBMJEwO@bka3midnkfzf3x2fhhsc-mysql.services.clever-cloud.com:3306/bka3midnkfzf3x2fhhsc";
        String usuario = "uupbutohl1nkok3y";
        String clave = "PteJ5yon3WRDjzBMJEwO";

        try {
            Connection conn = DriverManager.getConnection(url, usuario, clave);
            System.out.println("Conexión exitosa a Clever Cloud");
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error al conectar: " + e.getMessage());
        }
        }
    }
