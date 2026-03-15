import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            Connection connection=DriverManager.getConnection(DataDemo.url,DataDemo.user,DataDemo.pass);
            Scanner sc=new Scanner(System.in);

            System.out.println("Enter the employee id:");
            int id=sc.nextInt();

            System.out.println("Enter the name: ");
            String name=sc.next();

            String query="INSERT INTO employee VALUES(?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setInt(1,id);
            preparedStatement.setString(2,name);

            int res = preparedStatement.executeUpdate();
            System.out.println(res+" row inserted successfully");
            connection.close();

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

}
