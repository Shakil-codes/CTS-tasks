package StudentDAO;

import java.sql.*;

public class StudentDAO {

    String dbUrl = "jdbc:mysql://localhost:3306/college";
    String dbUser = "root";
    String dbPassword = "Shark@2005";

    public void insertStudent(
            int studentId,
            String studentName,
            int studentAge) {

        String insertQuery =
                "INSERT INTO students VALUES(?,?,?)";

        try {

            Connection connection =
                    DriverManager.getConnection(
                            dbUrl,dbUser,dbPassword);

            PreparedStatement preparedStatement =
                    connection.prepareStatement(insertQuery);

            preparedStatement.setInt(1,studentId);
            preparedStatement.setString(2,studentName);
            preparedStatement.setInt(3,studentAge);

            preparedStatement.executeUpdate();

            connection.close();

        } catch(Exception error) {
            error.printStackTrace();
        }
    }

    public void updateStudent(
            int studentId,
            String updatedName) {

        String updateQuery =
                "UPDATE students SET name=? WHERE id=?";

        try {

            Connection connection =
                    DriverManager.getConnection(
                            dbUrl,dbUser,dbPassword);

            PreparedStatement preparedStatement =
                    connection.prepareStatement(updateQuery);

            preparedStatement.setString(1,updatedName);
            preparedStatement.setInt(2,studentId);

            preparedStatement.executeUpdate();

            connection.close();

        } catch(Exception error) {
            error.printStackTrace();
        }
    }
}
