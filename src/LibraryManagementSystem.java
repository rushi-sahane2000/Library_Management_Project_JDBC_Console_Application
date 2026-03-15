import java.sql.*;
import java.util.Scanner;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        try {
            Connection con= DriverManager.getConnection(Library_config.url
            ,Library_config.user,Library_config.pass);
            Scanner sc=new Scanner(System.in);
            while (true)
            {
                System.out.println("*============== Welcome To Library Management System ===========*");

                System.out.println("1.Show All Books");
                System.out.println("2.Insert New Book");
                System.out.println("3.Update Book Information");
                System.out.println("4.Remove Book From Library");
                System.out.println("5.Issue Book For Reading");
                System.out.println("6.Return The Issue Book");
                System.out.println("7.Exit From Library Management System");

                System.out.println("Choose The Given Option:");
                int choice=sc.nextInt();

                switch (choice)
                {
                    case 1:
                        Statement statement=con.createStatement();
                        ResultSet resultSet=statement.executeQuery("select * from library");

                        while ( resultSet.next())
                        {
                            System.out.println(resultSet.getInt("bid")+" | "+resultSet.getString("bname")+
                                    " | "+resultSet.getDouble("bprice"));
                        }
                        break;
                    case 2:
                        System.out.println("Enter the bookId:");
                        int bid=sc.nextInt();

                        System.out.println("Enter the book name:");
                        sc.nextLine();
                        String bname=sc.nextLine();

                        System.out.println("Enter the Book price:");
                        double bprice=sc.nextDouble();

                        PreparedStatement ps=con.prepareStatement("insert into library values(?,?,?)");

                        ps.setInt(1,bid);
                        ps.setString(2,bname);
                        ps.setDouble(3,bprice);

                        int res = ps.executeUpdate();
                        System.out.println(res+" Data Insert Successfully...!!!!!");
                        break;
                    case 3:
                        System.out.println("Enter the book Id:");
                        int updatebid=sc.nextInt();

                        System.out.println("Enter the New Book Name:");
                        sc.nextLine();
                        String newname=sc.nextLine();

                        PreparedStatement ps1 =con.prepareStatement("update library set bname=? where bid=?");
                        ps1.setString(1,newname);
                        ps1.setInt(2,updatebid);

                        int res1 = ps1.executeUpdate();

                        if (res1>0)
                            System.out.println("Update Book Name SuccessFully......!!!!");
                        else
                            System.out.println("SQL Exception occur");
                        break;
                    case 4:
                        System.out.println("Enter the book Id :");
                        int deletebid=sc.nextInt();

                        PreparedStatement ps2=con.prepareStatement("DELETE FROM library WHERE bid=?");

                        ps2.setInt(1,deletebid);

                        int res3 = ps2.executeUpdate();
                        if (res3>0)
                            System.out.println("Delete Book SuccessFully..!!!");
                        else
                            System.out.println("SQL Exception Occur..!!!");
                        break;
                    case 5:
                        System.out.println("Enter the bid you Get Book:");
                        int getBookid=sc.nextInt();

                        PreparedStatement ps3=con.prepareStatement("select * from library where bid=?");

                        ps3.setInt(1,getBookid);

                        ResultSet res4 = ps3.executeQuery();

                        if(res4.next()) {
                            System.out.println(res4.getInt("bid") + " " + res4.getString("bname") + " " + res4.getDouble("bprice"));
                            System.out.println("Book Issue SuccessFully....!!!!");
                        }
                        else
                            System.out.println("Book Not Found...!!");

                        break;
                    case 6:
                        System.out.println("Enter the ID Entry In Library Management System For Submit BOOK:");
                        int submitBid=sc.nextInt();

                        PreparedStatement ps5=con.prepareStatement("select * from library where bid=?");
                        ps5.setInt(1,submitBid);

                        ResultSet res5=ps5.executeQuery();

                        if (res5.next())
                            System.out.println("Book Submit SuccessFully");
                        else
                            System.out.println("Book Not Submitted....!!!");
                        break;
                    case 7:
                        System.out.println("Shutting Down....................!!!!!!!!");
                        System.exit(0);
                    default:
                        System.out.println("Enter Invalid Choice...!!!");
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
