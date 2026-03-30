package DAO;

import Moder.Product;
import Util.DataConnect;

import java.sql.*;
import java.util.*;

public class ProductDAO {

    public void add(Product p) throws Exception {
        String sql = "INSERT INTO products(name, brand, storage, color, price, stock, description, category_id) VALUES(?,?,?,?,?,?,?,?)";

        Connection conn = DataConnect.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, p.getName());
        ps.setString(2, p.getBrand());
        ps.setString(3, p.getStorage());
        ps.setString(4, p.getColor());
        ps.setDouble(5, p.getPrice());
        ps.setInt(6, p.getStock());
        ps.setString(7, p.getDescription());
        ps.setInt(8, p.getCategoryId());

        ps.executeUpdate();
        conn.close();
    }

    public List<Product> getAll() throws Exception {
        List<Product> list = new ArrayList<>();

        Connection conn = DataConnect.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while (rs.next()) {
            Product p = new Product();
            p.setName(rs.getString("name"));
            p.setPrice(rs.getDouble("price"));
            list.add(p);
        }

        conn.close();
        return list;
    }

    public List<Product> search(String key) throws Exception {
        List<Product> list = new ArrayList<>();

        String sql = "SELECT * FROM products WHERE name LIKE ?";

        Connection conn = DataConnect.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + key + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Product p = new Product();
            p.setName(rs.getString("name"));
            list.add(p);
        }

        conn.close();
        return list;
    }
}