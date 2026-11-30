import java.sql.*;
import java.util.Scanner;

public class Product_jdbc {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String url="jdbc:mysql://localhost:3306/store_db";
        String username="root";
        String password="Admin@123";
        try{
            Connection con =DriverManager.getConnection(url,username,password);
            System.err.println("database connected.........");

          do{  System.out.println("-------product details---------");
            System.out.println("1.add products ");
            System.out.println("2.view products");
            System.out.println("3.update products ");
            System.out.println("4.delete products");
            System.out.println("5.exit");

            System.out.println("enter choice :");
            int c=sc.nextInt();

            switch(c){
                case 1:
                    System.out.println("enter id :");
                    int id=sc.nextInt();
                    System.out.println("enter name :");
                    String name=sc.next();
                    System.out.println("enter category");
                    String category=sc.next();
                    System.out.println("enter price :");
                   
                    double price=sc.nextDouble();
                    System.out.println("enterstock quantity");
                    int stock=sc.nextInt();

                    String insertquery="INSERT INTO products VALUES(?,?,?,?,?)";
                    PreparedStatement ps=con.prepareStatement(insertquery);
                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3,category);
                    ps.setDouble(4,price);
                    ps.setInt(5, stock);
                    ps.executeUpdate();
                break;
                case 2:
                    String viewQuery="Select * from products VALUES(?,?,?,?,?)";
                   Statement st=con.createStatement();
                   ResultSet rs=st.executeQuery(viewQuery);
                   while(rs.next()){
                    System.out.println(rs.getInt("product_id"));
                    System.out.println(rs.getString("product_name"));
                    System.out.println(rs.getString("category"));
                    System.out.println(rs.getDouble("price"));
                    System.out.println(rs.getInt("stock"));
                    
                   }

                   break;
                case 3:
                    String update="update products set price=? where product_id=?";
                    PreparedStatement ps1=con.prepareStatement(update);
                    System.out.println("enter id");
                    int u_id=sc.nextInt();
                    System.out.println("enter price :");
                    int u_price=sc.nextInt();
                    ps1.setInt(1,u_price);
                    ps1.setInt(2,u_id);
                    ps1.executeUpdate();

                    break;
                case 4:
                    String delete="delete from products where product_id=?";
                    PreparedStatement ps2=con.prepareStatement(delete);
                    System.out.println("enter id");
                    int d_id=sc.nextInt();
                    ps2.setInt(1,d_id);
                    ps2.executeUpdate();
                    break;
                case 5:
                    System.out.println("Exiting......");
                    System.exit(0);
                    break;
                default:
                    System.out.println("invalid choice ");
                    break;

                    
            }
        }while(true);

        }catch(Exception e){
            System.out.println("Error !!");        
        }
    }
    
}
