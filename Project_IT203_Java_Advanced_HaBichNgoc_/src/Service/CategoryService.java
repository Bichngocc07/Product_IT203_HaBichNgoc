package Service;

import DAO.CategoryDAO;
import Moder.Category;

import java.util.List;

public class CategoryService {

    CategoryDAO dao = new CategoryDAO();

    public void add(Category c) throws Exception {
        dao.add(c);
    }

    public void show() throws Exception {
        List<Category> list = dao.getAll();

        for (Category c : list) {
            System.out.println(c.getId() + " - " + c.getName());
        }
    }
}