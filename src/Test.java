import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Test {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection= DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "Rushi@845977"

            );

            Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery("select * from employee");


            while (resultSet.next())
            {
                System.out.println(resultSet.getInt("empid")+" "+ resultSet.getString("empname"));
            }

            connection.close();

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }


    }
}
