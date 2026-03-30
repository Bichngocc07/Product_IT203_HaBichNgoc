import DAO.*;
import Moder.*;

import java.util.*;

public class Main {

    static User currentUser = null;

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();
        ProductDAO productDAO = new ProductDAO();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Đăng ký");
            System.out.println("2. Đăng nhập");
            System.out.println("0. Thoát");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    User u = new User();

                    System.out.print("Tên: ");
                    u.setName(sc.nextLine());

                    System.out.print("Email: ");
                    u.setEmail(sc.nextLine());

                    System.out.print("Pass: ");
                    u.setPassword(sc.nextLine());

                    userDAO.register(u);
                    break;

                case 2:
                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Pass: ");
                    String pass = sc.nextLine();

                    currentUser = userDAO.login(email, pass);

                    if (currentUser != null) {
                        System.out.println("Login OK (" + currentUser.getRole() + ")");

                        if (currentUser.getRole().equals("ADMIN")) {
                            menuAdmin(sc, productDAO);
                        } else {
                            menuCustomer(sc, productDAO);
                        }
                    } else {
                        System.out.println("Sai!");
                    }
                    break;

                case 0:
                    return;
            }
        }
    }

    // ================= ADMIN =================
    public static void menuAdmin(Scanner sc, ProductDAO dao) throws Exception {
        while (true) {
            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển thị sản phẩm");
            System.out.println("3. Tìm kiếm sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Đăng xuất");
            System.out.println("0. Thoát");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    Product p = new Product();

                    System.out.print("Tên: ");
                    p.setName(sc.nextLine());

                    System.out.print("Giá: ");
                    p.setPrice(Double.parseDouble(sc.nextLine()));

                    System.out.print("Kho: ");
                    p.setStock(Integer.parseInt(sc.nextLine()));

                    dao.add(p);
                    System.out.println("Thêm thành công");
                    break;

                case 2:
                    for (Product x : dao.getAll()) {
                        System.out.println(x.getName());
                    }
                    break;

                case 3:
                    System.out.print("Nhập tên: ");
                    String key = sc.nextLine();

                    for (Product x : dao.search(key)) {
                        System.out.println(x.getName());
                    }
                    break;

                case 4:
                    System.out.println("Xóa sản phẩm (bạn chưa code DAO.delete)");
                    break;

                case 5:
                    return;

                case 0:
                    System.exit(0);
            }
        }
    }

    // ================= CUSTOMER =================
    public static void menuCustomer(Scanner sc, ProductDAO dao) throws Exception {
        while (true) {
            System.out.println("\n========== CUSTOMER MENU ==========");
            System.out.println("1. Hiển thị sản phẩm");
            System.out.println("2. Tìm kiếm sản phẩm");
            System.out.println("3. Thêm vào giỏ hàng");
            System.out.println("4. Đặt hàng");
            System.out.println("5. Xem đơn hàng");
            System.out.println("6. Đăng xuất");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    for (Product p : dao.getAll()) {
                        System.out.println(p.getName() + " - " + p.getPrice());
                    }
                    break;

                case 2:
                    System.out.print("Nhập tên: ");
                    String key = sc.nextLine();

                    for (Product p : dao.search(key)) {
                        System.out.println(p.getName());
                    }
                    break;

                case 3:
                    System.out.println("Thêm vào giỏ hàng (chưa implement)");
                    break;

                case 4:
                    System.out.println("Đặt hàng (chưa implement)");
                    break;

                case 5:
                    System.out.println("Xem đơn hàng (chưa implement)");
                    break;

                case 6:
                    return; // logout

                case 0:
                    System.exit(0);
            }
        }
    }
}