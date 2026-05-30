import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class StudentDAO {

    private static final String URL =
            "jdbc:sqlite:students.db";

    public void insertStudent(int id, String name) {

        try {

            Connection con =
                    DriverManager.getConnection(URL);

            String sql =
                    "INSERT INTO students(id,name) VALUES(?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);

            ps.executeUpdate();

            System.out.println("Student inserted");

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    public void updateStudent(int id, String newName) {

        try {

            Connection con =
                    DriverManager.getConnection(URL);

            String sql =
                    "UPDATE students SET name=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, newName);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Student updated");

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        dao.insertStudent(3, "Kiran");

        dao.updateStudent(3, "Arun");
    }
}