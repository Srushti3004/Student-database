import java.sql.*;
import java.util.*;

class Product {
    int id;
    String name;
    double price;
    int qty;

    Product(int id, String name, double price, int qty) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.qty = qty;
    }
}

public class ShoppingCRUD {

    static final String URL = "jdbc:mysql://localhost:3306/Shopping";
    static final String USER = "root";  
    static final String PASS = "123456789";     

    static Connection con;

    static void connect() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(URL, USER, PASS);
        System.out.println("Connected to Database Successfully!");
    }

  
    static void addProduct(Product p) throws Exception {
        String sql = "INSERT INTO products (id, name, price, qty) VALUES (?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, p.id);
        pst.setString(2, p.name);
        pst.setDouble(3, p.price);
        pst.setInt(4, p.qty);
        pst.executeUpdate();
        System.out.println("Product Added Successfully!");
    }

    // 🔹 READ
    static void viewProducts() throws Exception {
        String sql = "SELECT * FROM products";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n Product List:");
        System.out.println("ID\tName\t\tPrice\tQty");
        System.out.println("-----------------------------------");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + "\t" + rs.getString("name") + "\t\t" +
                               rs.getDouble("price") + "\t" + rs.getInt("qty"));
        }
    }

  
    static void updateProduct(int id, double newPrice, int newQty) throws Exception {
        String sql = "UPDATE products SET price = ?, qty = ? WHERE id = ?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setDouble(1, newPrice);
        pst.setInt(2, newQty);
        pst.setInt(3, id);

        int rows = pst.executeUpdate();
        if (rows > 0)
            System.out.println(" Product Updated Successfully!");
        else
            System.out.println(" Product Not Found!");
    }

    
    static void deleteProduct(int id) throws Exception {
        String sql = "DELETE FROM products WHERE id = ?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, id);

        int rows = pst.executeUpdate();
        if (rows > 0)
            System.out.println("Product Deleted Successfully!");
        else
            System.out.println("Product Not Found!");
    }

   
    public static void main(String[] args) {
        try {
            connect();
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n------ SHOPPING CRUD MENU ------");
                System.out.println("1. Add Product");
                System.out.println("2. View Products");
                System.out.println("3. Update Product");
                System.out.println("4. Delete Product");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int ch = sc.nextInt();

                switch (ch) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter Name: ");
                        String name = sc.next();
                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();
                        addProduct(new Product(id, name, price, qty));
                        break;

                    case 2:
                        viewProducts();
                        break;

                    case 3:
                        System.out.print("Enter Product ID to Update: ");
                        int uid = sc.nextInt();
                        System.out.print("Enter New Price: ");
                        double nprice = sc.nextDouble();
                        System.out.print("Enter New Quantity: ");
                        int nqty = sc.nextInt();
                        updateProduct(uid, nprice, nqty);
                        break;

                    case 4:
                        System.out.print("Enter Product ID to Delete: ");
                        int did = sc.nextInt();
                        deleteProduct(did);
                        break;

                    case 5:
                        System.out.println("Exiting... Thank You!");
                        sc.close();
                        con.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
