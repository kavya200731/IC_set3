
import java.sql.*;
import java.util.Scanner;

// Database Connection
class DBConnection {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:mysql://localhost:3306/store_db";
        String username = "root";

        // Enter your MySQL root password here
        String password = "MySQL@123";

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(url, username, password);
    }
}

public class ProductInventoryManagement {

    static Scanner sc = new Scanner(System.in);

    // 1. Insert Product
    public static void insertProduct() throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int stock = sc.nextInt();

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, category);
        ps.setDouble(4, price);
        ps.setInt(5, stock);

        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ?
                "Product Inserted Successfully!" : "Insertion Failed!");

        ps.close();
        con.close();
    }

    // 2. Display Products
    public static void displayProducts() throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM products";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n----- Product Details -----");

        while (rs.next()) {

            System.out.println("Product ID: " + rs.getInt("product_id"));
            System.out.println("Product Name: " + rs.getString("product_name"));
            System.out.println("Category: " + rs.getString("category"));
            System.out.println("Price: " + rs.getDouble("price"));
            System.out.println("Stock Quantity: " + rs.getInt("stock_quantity"));

            System.out.println("--------------------------");
        }

        rs.close();
        st.close();
        con.close();
    }

    // 3. Update Product
    public static void updateProduct() throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE products SET price = ? WHERE product_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();

        ps.setDouble(1, price);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ?
                "Product Updated Successfully!" : "Product Not Found!");

        ps.close();
        con.close();
    }

    // 4. Delete Product
    public static void deleteProduct() throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM products WHERE product_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Product ID to Delete: ");
        int id = sc.nextInt();

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        System.out.println(rows > 0 ?
                "Product Deleted Successfully!" : "Product Not Found!");

        ps.close();
        con.close();
    }

    // 5. Main Method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== PRODUCT INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:
                        insertProduct();
                        break;

                    case 2:
                        displayProducts();
                        break;

                    case 3:
                        updateProduct();
                        break;

                    case 4:
                        deleteProduct();
                        break;

                    case 5:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());

            }

        } while (choice != 5);

        sc.close();
    }
}
