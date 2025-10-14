package Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Myconn {
	static Connection getConnection() throws SQLException, ClassNotFoundException {
		//Class.forName("oracle.jdbc.Driver.OracleDriver");
		String url="jdbc:oracle:thin:@localhost:1521/orcl";
		String userName="scott";
		String passWord = "tiger";
		Connection conn = DriverManager.getConnection(url, userName, passWord);
		return conn;
		
	}

}