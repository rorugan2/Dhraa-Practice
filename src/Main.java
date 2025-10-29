import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:practice.db";

        try {
            //Class.forName("org.sqlite.JDBC");
            Connection c = DriverManager.getConnection(url);
            Statement st = c.createStatement();

            String table = "CREATE TABLE IF NOT EXISTS students (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, marks INTEGER)";
            st.execute(table);

            String insert1 = "INSERT INTO students(name, marks) VALUES('Ram', 85)";
            String insert2 = "INSERT INTO students(name, marks) VALUES('Nagesh', 90)";

            st.executeUpdate(insert1);
            st.executeUpdate(insert2);

            ResultSet r = st.executeQuery("SELECT * FROM students");
            while (r.next()) {
                int id = r.getInt("id");
                String name = r.getString("name");
                int marks = r.getInt("marks");
                System.out.println(id + " " + name + " " + marks);
            }

            r.close();
            st.close();
            c.close();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        //} //catch (ClassNotFoundException e) {
           // throw new RuntimeException(e);
        }
    }
}
