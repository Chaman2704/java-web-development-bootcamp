import java.sql.Connection;
import java.sql.DriverManager;

public class Dbconnect {
	
	  static Connection connection = null;

	    public static Connection getConnection() {

	        try {

	            Class.forName("com.mysql.cj.jdbc.Driver");

	            connection = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/summer?useSSL=false&serverTimezone=UTC",
	                    "root",
	                    "thrones2704");

	            System.out.println("connection successful");

	        } catch (Exception e) {

	            System.out.println("not successful " + e);

	        }

	        return connection;
	    }

	    public static void main(String[] args) {

	        getConnection();

	    }

}
