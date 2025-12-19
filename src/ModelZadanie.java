import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class ModelZadanie {
    private Connection conn;
    private Statement stat;

    private final String DB_URL = "jdbc:mysql://localhost:3306/todoList?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private final String DB_USER = "admin";
    private final String DB_PASSWORD = "MojeHaslo123";

    public ModelZadanie() {
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            stat = conn.createStatement();
            createTable();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void createTable() {
        try {
            String query = """
                CREATE TABLE IF NOT EXISTS zadania (
                    id INTEGER PRIMARY KEY AUTO_INCREMENT,
                    tresc VARCHAR(255) NOT NULL,
                    status VARCHAR(255) NOT NULL
                )""";
            stat.execute(query);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public void addNewTask(String tresc, String status) {
        String query = "INSERT INTO zadania (tresc, status) VALUES (?, ?)";
        try (PreparedStatement prepared = conn.prepareStatement(query)) {
            prepared.setString(1, tresc);
            prepared.setString(2, status);
            prepared.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteTask(int id){
        String query = "DELETE FROM zadania WHERE id = ?";
        try(PreparedStatement preparedStatement = conn.prepareStatement(query)){
            preparedStatement.setInt(1,id);
            preparedStatement.executeUpdate();
        } catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public ArrayList<Object[]> selectAllTasks(){
        String query = "SELECT * FROM zadania";
        ArrayList<Object[]> tasks = new ArrayList<>();
        try{
            ResultSet resultSet = stat.executeQuery(query);
            while(resultSet.next()){
                tasks.add(new Object[]{resultSet.getInt("id"),resultSet.getString("tresc"),resultSet.getString("status")});
            }
        } catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return tasks;
    }

}