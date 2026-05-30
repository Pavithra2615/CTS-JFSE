import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class BasicJDBCConnection {

    public static void main(String[] args) {

        try {

            Class.forName("org.sqlite.JDBC");

            Connection con =
                DriverManager.getConnection(
                "jdbc:sqlite:students.db");

            Statement stmt =
                con.createStatement();

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS students(id INTEGER, name TEXT)"
            );

            stmt.executeUpdate(
                "INSERT INTO students VALUES(1,'Ravi')"
            );

            stmt.executeUpdate(
                "INSERT INTO students VALUES(2,'Anu')"
            );

            ResultSet rs =
                stmt.executeQuery(
                "SELECT * FROM students"
            );

            while(rs.next()) {

                System.out.println(
                    rs.getInt("id")
                    + " "
                    + rs.getString("name")
                );
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}