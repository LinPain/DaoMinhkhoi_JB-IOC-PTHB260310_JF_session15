package bai1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MovieManager<Movie> manager = new MovieManager<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Thêm sẵn dữ liệu mẫu giống hình ảnh mẫu của bạn để test nhanh
        manager.addMovie(new Movie("01", "Na tra", "Nguyễn Công Hưởng", LocalDate.parse("23-02-2025", dateFormatter), 9.5));
        manager.addMovie(new Movie("02", "Tây Du Ký", "Không Biết", LocalDate.parse("01-01-1973", dateFormatter), 7.9));

        int choice = -1;

        while (choice != 7) {
            System.out.println("\nChọn chức năng:");
            System.out.println("1. Thêm phim");
            System.out.println("2. Xóa phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Hiển thị phim");
            System.out.println("5. Tìm kiếm phim theo tên");
            System.out.println("6. Lọc phim theo rating");
            System.out.println("7. Thoát");
            System.out.print("Mời bạn chọn: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Xử lý trôi dòng
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Vui lòng nhập một số nguyên hợp lệ từ 1 đến 7!");
                scanner.nextLine(); // Xóa bộ nhớ đệm lỗi
                continue;
            }

            switch (choice) {
                case 1: // THÊM PHIM MỚI
                    System.out.println("Nhập ID phim:");
                    String id = scanner.nextLine().trim();

                    System.out.println("Nhập tiêu đề phim:");
                    String title = scanner.nextLine().trim();

                    System.out.println("Nhập đạo diễn:");
                    String director = scanner.nextLine().trim();

                    LocalDate releaseDate = null;
                    while (releaseDate == null) {
                        System.out.println("Nhập ngày phát hành (dd-MM-yyyy):");
                        String dateStr = scanner.nextLine().trim();
                        try {
                            releaseDate = LocalDate.parse(dateStr, dateFormatter);
                        } catch (DateTimeParseException e) {
                            System.out.println("Lỗi: Sai định dạng ngày! Hãy nhập đúng dạng ngày-tháng-năm (Ví dụ: 23-02-2025).");
                        }
                    }

                    double rating = -1;
                    while (rating < 0 || rating > 10) {
                        System.out.println("Nhập rating:");
                        try {
                            rating = scanner.nextDouble();
                            scanner.nextLine(); // Trôi dòng
                            if (rating < 0 || rating > 10) {
                                System.out.println("Lỗi: Rating phải nằm trong khoảng từ 0.0 đến 10.0!");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Lỗi: Giá trị nhập vào cho Rating phải là số!");
                            scanner.nextLine(); // Xóa giá trị lỗi
                        }
                    }

                    manager.addMovie(new Movie(id, title, director, releaseDate, rating));
                    System.out.println("Phim đã được thêm thành công.");
                    break;

                case 2: // XÓA PHIM
                    System.out.println("Nhập ID phim cần xóa:");
                    String removeId = scanner.nextLine().trim();
                    if (manager.removeMovie(removeId)) {
                        System.out.println("Phim đã được xóa thành công.");
                    } else {
                        System.out.println("Không tìm thấy phim muốn xóa !");
                    }
                    break;

                case 3: // SỬA PHIM
                    System.out.println("Mời nhập id phim muốn sửa :");
                    String editId = scanner.nextLine().trim();
                    Movie editMovie = manager.getMovieById(editId);

                    if (editMovie == null) {
                        System.out.println("Không tìm thấy phim với id = " + editId);
                    } else {
                        System.out.println("Nhập tiêu đề phim:");
                        editMovie.setTitle(scanner.nextLine().trim());

                        System.out.println("Nhập đạo diễn:");
                        editMovie.setDirector(scanner.nextLine().trim());

                        LocalDate newDate = null;
                        while (newDate == null) {
                            System.out.println("Nhập ngày phát hành (dd-MM-yyyy):");
                            String dateStr = scanner.nextLine().trim();
                            try {
                                newDate = LocalDate.parse(dateStr, dateFormatter);
                                editMovie.setReleaseDate(newDate);
                            } catch (DateTimeParseException e) {
                                System.out.println("Lỗi: Sai định dạng ngày! Thử lại.");
                            }
                        }

                        double newRating = -1;
                        while (newRating < 0 || newRating > 10) {
                            System.out.println("Nhập rating:");
                            try {
                                newRating = scanner.nextDouble();
                                scanner.nextLine();
                                if (newRating >= 0 && newRating <= 10) {
                                    editMovie.setRating(newRating);
                                } else {
                                    System.out.println("Lỗi: Rating từ 0.0 đến 10.0!");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Lỗi: Điểm số phải là kiểu số!");
                                scanner.nextLine();
                            }
                        }
                        System.out.println("Cập nhật phim thành công !");
                    }
                    break;

                case 4: // HIỂN THỊ PHIM
                    System.out.println("Danh sách phim:");
                    List<Movie> allMovies = manager.getAllMovies();
                    if (allMovies.isEmpty()) {
                        System.out.println("(Danh sách trống)");
                    } else {
                        for (Movie m : allMovies) {
                            System.out.println(m);
                        }
                    }
                    break;

                case 5: // TÌM KIẾM THEO TÊN
                    System.out.println("Nhập tiêu đề phim để tìm kiếm:");
                    String searchTitle = scanner.nextLine().trim();
                    List<Movie> foundMovies = manager.searchByTitle(searchTitle);
                    if (foundMovies.isEmpty()) {
                        System.out.println("Không tìm thấy phim");
                    } else {
                        for (Movie m : foundMovies) {
                            System.out.println("Phim tìm thấy: " + m);
                        }
                    }
                    break;

                case 6: // LỌC THEO RATING (> 8.0)
                    System.out.println("Nhập rating tối thiểu để lọc:");
                    double minFilter = 8.0; // Mặc định theo yêu cầu bảng mô tả: lọc phim có rating > 8.0
                    try {
                        minFilter = scanner.nextDouble();
                        scanner.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Lỗi: Nhập sai định dạng số! Hệ thống tự động áp dụng mức lọc mặc định > 8.0");
                        scanner.nextLine();
                        minFilter = 8.0;
                    }

                    System.out.println("Phim có rating lớn hơn " + minFilter + ":");
                    List<Movie> filteredMovies = manager.filterByRating(minFilter);
                    if (filteredMovies.isEmpty()) {
                        System.out.println("(Không có bộ phim nào đạt mức rating này)");
                    } else {
                        for (Movie m : filteredMovies) {
                            System.out.println(m);
                        }
                    }
                    break;

                case 7: // THOÁT
                    System.out.println("Đã đóng chương trình quản lý.");
                    break;

                default:
                    System.out.println("Chức năng không hợp lệ, vui lòng chọn lại (1-7).");
            }
        }
        scanner.close();
    }
}
