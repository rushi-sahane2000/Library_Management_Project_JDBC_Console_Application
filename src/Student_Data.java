import java.sql.*;
import java.util.Scanner;

public class Student_Data {
    public static void main(String[] args) throws SQLException {
        try {
            Connection connection= DriverManager.getConnection(Student_config.url,Student_config.user,Student_config.pass);
            Scanner sc=new Scanner(System.in);

            while (true)
            {
                System.out.println("*======== Welcome To Student Management System ========*");
                System.out.println("1. Insert Student Data");
                System.out.println("2. Show All Students Data");
                System.out.println("3. Update Student Data through id");
                System.out.println("4. Delete Student Data through id");
                System.out.println("5. Exit");

                System.out.println("Enter the choice:");
                int choice=sc.nextInt();

                switch (choice)
                {
                    case 1:
                        System.out.println("Enter the student id:");
                        int id=sc.nextInt();

                        System.out.println("Enter the student name:");
                        sc.nextLine(); // clear buffer
                        String name = sc.nextLine();

                        System.out.println("Enter the student mark:");
                        double marks=sc.nextDouble();

                        PreparedStatement ps=connection.prepareStatement("insert into student values(?,?,?)");

                        ps.setInt(1,id);
                        ps.setString(2,name);
                        ps.setDouble(3,marks);

                        int res = ps.executeUpdate();
                        System.out.println("Insert data successfully:"+res);
                        break;
                    case 2:
                        Statement statement=connection.createStatement();
                        ResultSet resultSet=statement.executeQuery("select * from student");
                        System.out.println("ID"+ "|   "+"   Name  "+"   | "+"    Marks  ");
                        while (resultSet.next())
                        {
                            System.out.println(resultSet.getInt("id")+" | "+resultSet.getString("name")+" | "+ resultSet.getDouble("marks"));
                        }
                        break;
                    case 3:
                        System.out.println("Enter the student id:");
                        int updateid=sc.nextInt();

                        System.out.println("Enter the new update name");
                        sc.nextLine(); // clear buffer
                        String newname = sc.nextLine();

                        PreparedStatement preparedStatement=connection.prepareStatement("update student set name=? where id=?");

                        preparedStatement.setString(1,newname);
                        preparedStatement.setInt(2,updateid);

                        int res1 = preparedStatement.executeUpdate();
                        if (res1>0)
                            System.out.println("Data Update Successfully!!");
                        else
                            System.out.println("Data not Found !!!");
                        break;
                    case 4:
                        System.out.println("Enter the student id:");
                        int deleteid=sc.nextInt();

                        PreparedStatement preparedStatement1=connection.prepareStatement("delete from student where id=?");

                        preparedStatement1.setInt(1,deleteid);

                        int res2 = preparedStatement1.executeUpdate();
                        if (res2>0)
                            System.out.println("Student Data Delete Sucessfully!!!");
                        else
                            System.out.println("Student id not found SQL Exception Occur");
                        break;
                    case 5:
                        System.out.println("Shutting Down System......!!!!");
                        System.exit(0);
                    default:
                        System.out.println("Enter invalid Choice!");
                }
            }
        }
        catch (SQLException e)
        {
            System.out.println("SQL ERROR:"+e.getMessage());
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
