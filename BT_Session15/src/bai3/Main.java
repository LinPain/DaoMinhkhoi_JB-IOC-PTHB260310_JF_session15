package bai3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Khởi tạo danh sách quản lý sản phẩm tổng hệ thống (List Interface)
        List<Product> globalProductList = new ArrayList<>();

        // Khởi tạo cấu trúc Map để quản lý các Đơn hàng (Key: Mã chuỗi số hóa đơn, Value: Đối tượng Order)
        Map<String, Order> globalOrderMap = new HashMap<>();

        // Thêm trước một vài dữ liệu mẫu để việc kiểm thử hệ thống nhanh chóng
        globalProductList.add(new Product(101, "Chuột Gaming Logitech", 450000));
        globalProductList.add(new Product(102, "Bàn phím cơ Akko", 1250000));
        globalProductList.add(new Product(103, "Tai nghe HyperX Cloud", 1850000));

        int choice = -1;

        while (choice != 0) {
            System.out.println("\n============= MENU =============");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm");
            System.out.println("3. Hiển thị sản phẩm");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Thêm sản phẩm vào đơn hàng");
            System.out.println("6. Hiển thị đơn hàng");
            System.out.println("0. Thoát");
            System.out.println("================================");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Tránh trôi dòng nhập liệu chuỗi kế tiếp
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên tương ứng từ menu định sẵn!");
                scanner.nextLine(); // Dọn dẹp lỗi bộ nhớ đệm scanner
                continue;
            }

            switch (choice) {
                case 1: // THÊM SẢN PHẨM MỚI (Bắt ngoại lệ giá <= 0)
                    System.out.print("Nhập mã số ID sản phẩm (Số nguyên): ");
                    int newId = 0;
                    try {
                        newId = scanner.nextInt();
                        scanner.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Lỗi: Mã ID sản phẩm bắt buộc phải là ký tự số!");
                        scanner.nextLine();
                        break;
                    }

                    System.out.print("Nhập tên gọi sản phẩm: ");
                    String newName = scanner.nextLine().trim();

                    System.out.print("Nhập đơn giá niêm yết bán ra: ");
                    double newPrice = 0;
                    try {
                        newPrice = scanner.nextDouble();
                        scanner.nextLine();

                        // Rào chắn điều kiện nghiệp vụ
                        if (newPrice <= 0) {
                            throw new InvalidProductPriceException("Lỗi: Giá bán sản phẩm phải lớn hơn 0 VNĐ!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Lỗi: Đơn giá nhập vào phải ở định dạng số thực thích hợp!");
                        scanner.nextLine();
                        break;
                    } catch (InvalidProductPriceException e) {
                        System.out.println(e.getMessage());
                        break;
                    }

                    globalProductList.add(new Product(newId, newName, newPrice));
                    System.out.println("-> Hệ thống đã ghi nhận thêm sản phẩm mới thành công.");
                    break;

                case 2: // XÓA SẢN PHẨM THEO ID (Bắt ngoại lệ sản phẩm không tồn tại)
                    System.out.print("Nhập ID sản phẩm mà bạn muốn xóa khỏi hệ thống: ");
                    int removeId = 0;
                    try {
                        removeId = scanner.nextInt();
                        scanner.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Lỗi: ID sản phẩm cần xóa phải là số!");
                        scanner.nextLine();
                        break;
                    }

                    Product productToDelete = null;
                    for (Product p : globalProductList) {
                        if (p.getId() == removeId) {
                            productToDelete = p;
                            break;
                        }
                    }

                    try {
                        if (productToDelete == null) {
                            throw new ProductNotFoundException("Lỗi: Không tìm thấy sản phẩm mang mã ID [" + removeId + "] để tiến hành xóa!");
                        }
                        globalProductList.remove(productToDelete);
                        System.out.println("-> Đã thực hiện xóa bỏ sản phẩm thành công.");
                    } catch (ProductNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3: // HIỂN THỊ DANH SÁCH SẢN PHẨM HIỆN CÓ
                    System.out.println("\n--- DANH SÁCH SẢN PHẨM TRONG KHO CỬA HÀNG ---");
                    if (globalProductList.isEmpty()) {
                        System.out.println("(Hiện kho hàng trống, không có sản phẩm khả dụng)");
                    } else {
                        globalProductList.forEach(System.out::println);
                    }
                    break;

                case 4: // TẠO ĐƠN HÀNG MỚI LƯU TRỮ VÀO MAP
                    System.out.print("Mời đặt Mã chuỗi ký tự định danh Đơn hàng (Ví dụ: HD01, HD02): ");
                    String orderKey = scanner.nextLine().trim();

                    if (globalOrderMap.containsKey(orderKey)) {
                        System.out.println("Lỗi: Mã đơn hàng này đã tồn tại sẵn trong hệ thống sổ sách!");
                        break;
                    }

                    System.out.print("Nhập mã số ID của đơn (Số nguyên): ");
                    int orderIdNum = 0;
                    try {
                        orderIdNum = scanner.nextInt();
                        scanner.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Lỗi: Mã số ID đơn hàng phải nhập dạng số nguyên!");
                        scanner.nextLine();
                        break;
                    }

                    globalOrderMap.put(orderKey, new Order(orderIdNum));
                    System.out.println("-> Khởi tạo thành công phiên đơn hàng mới đính kèm khóa định danh: " + orderKey);
                    break;

                case 5: // THÊM SẢN PHẨM VÀO ĐƠN HÀNG (Kết hợp check Map & check List)
                    System.out.print("Nhập Mã khóa định danh Đơn hàng muốn thêm sản phẩm: ");
                    String targetOrderKey = scanner.nextLine().trim();

                    try {
                        if (!globalOrderMap.containsKey(targetOrderKey)) {
                            throw new OrderNotFoundException("Lỗi: Truy cập đơn hàng không tồn tại! Khóa hóa đơn '" + targetOrderKey + "' chưa được tạo.");
                        }

                        Order activeOrder = globalOrderMap.get(targetOrderKey);

                        System.out.print("Nhập ID mã số sản phẩm trong kho bạn muốn nhặt bỏ vào đơn: ");
                        int targetProdId = scanner.nextInt();
                        scanner.nextLine();

                        Product foundProduct = null;
                        for (Product p : globalProductList) {
                            if (p.getId() == targetProdId) {
                                foundProduct = p;
                                break;
                            }
                        }

                        if (foundProduct == null) {
                            throw new ProductNotFoundException("Lỗi: Mã sản phẩm này không tồn tại trong danh mục kho hàng tổng!");
                        }

                        // Thực hiện liên kết thêm phần tử
                        activeOrder.addProductToOrder(foundProduct);
                        System.out.println("-> Thêm sản phẩm '" + foundProduct.getName() + "' vào đơn '" + targetOrderKey + "' thành công.");

                    } catch (OrderNotFoundException | ProductNotFoundException e) {
                        System.out.println(e.getMessage());
                    } catch (InputMismatchException e) {
                        System.out.println("Lỗi: Dữ liệu nhập vào sai quy chuẩn định dạng!");
                        scanner.nextLine();
                    }
                    break;

                case 6: // HIỂN THỊ CHI TIẾT ĐƠN HÀNG THEO MÃ TRUY XUẤT MAP
                    System.out.print("Nhập Mã khóa đơn hàng bạn cần kiểm tra thông tin: ");
                    String findOrderKey = scanner.nextLine().trim();

                    try {
                        if (!globalOrderMap.containsKey(findOrderKey)) {
                            throw new OrderNotFoundException("Lỗi: Truy cập đơn hàng không tồn tại trong hệ thống Map dữ liệu!");
                        }
                        System.out.println("\n=== CHI TIẾT GIAO DỊCH HÓA ĐƠN ===");
                        globalOrderMap.get(findOrderKey).displayOrderDetails();
                    } catch (OrderNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Đã đóng chương trình làm việc. Xin chào tạm biệt!");
                    break;

                default:
                    System.out.println("Lỗi: Chức năng lựa chọn ngoài danh mục thiết kế (0 -> 6)!");
            }
        }
        scanner.close();
    }
}
