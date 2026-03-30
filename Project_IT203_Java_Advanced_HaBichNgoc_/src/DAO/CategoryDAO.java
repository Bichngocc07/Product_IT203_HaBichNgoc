package DAO;

import Moder.Category;
import Util.DataConnect;

import java.sql.*;
import java.util.*;

public class CategoryDAO {

    public void add(Category c) throws Exception {
        String sql = "INSERT INTO categories(name,description) VALUES(?,?)";

        Connection conn = DataConnect.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, c.getName());
        ps.setString(2, c.getDescription());

        ps.executeUpdate();
        conn.close();
    }

    public List<Category> getAll() throws Exception {
        List<Category> list = new ArrayList<>();

        Connection conn = DataConnect.getConnection();
        Statement st = conn.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM categories");

        while (rs.next()) {
            Category c = new Category();
            c.setId(rs.getInt("id"));
            c.setName(rs.getString("name"));
            c.setDescription(rs.getString("description"));
            list.add(c);
        }

        return list;
    }
}