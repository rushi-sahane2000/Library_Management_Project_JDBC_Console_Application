import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Student {
    public static void main(String[] args) throws SQLException {
        try {
        Connection con= DriverManager.getConnection(DataDemo.url,DataDemo.user,DataDemo.pass);
        Scanner sc=new Scanner(System.in);

            System.out.println("Enter the student id:");
            int id=sc.nextInt();

            System.out.println("Enter the student name:");
            String name=sc.next();

            System.out.println("Enter the student marks:");
            int marks=sc.nextInt();

            String query="insert into student values (?,?,?)";
            PreparedStatement ps=con.prepareStatement(query);

            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setInt(3,marks);

            int res = ps.executeUpdate();

            if (res>0)
            {                System.out.println("Data insert Successfully!");
            }
            else
            {
                System.out.println("Data do not insert");
                throw  new RuntimeException("SQL Exception found");
            }

            con.close();

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
