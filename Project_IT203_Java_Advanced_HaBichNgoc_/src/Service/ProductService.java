package Service;

import DAO.ProductDAO;
import Moder.Product;

import java.util.List;

public class ProductService {

    ProductDAO dao = new ProductDAO();

    public void add(Product p) throws Exception {

        if (p.getPrice() <= 0 || p.getStock() <= 0) {
            System.out.println("Lỗi dữ liệu");
            return;
        }

        dao.add(p);
    }

    public void show() throws Exception {
        List<Product> list = dao.getAll();

        for (Product p : list) {
            System.out.println(p.getId() + " | " + p.getName() + " | " + p.getPrice());
        }
    }
}