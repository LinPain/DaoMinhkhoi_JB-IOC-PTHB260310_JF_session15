package bai2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SubjectManager<Subject> manager = new SubjectManager<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Dữ liệu mẫu ban đầu để kiểm thử nhanh
        manager.addSubject(new Subject("IT01", "Lập trình Java Nâng Cao", 4, LocalDate.parse("15-08-2026", dateFormatter)));
        manager.addSubject(new Subject("IT02", "Cơ sở dữ liệu SQL", 3, LocalDate.parse("01-09-2026", dateFormatter)));
        manager.addSubject(new Subject("MATH", "Toán rời rạc ứng dụng", 4, LocalDate.parse("10-09-2026", dateFormatter)));

        int choice = -1;

        while (choice != 0) {
            System.out.println("\n================ HỆ THỐNG QUẢN LÝ MÔN HỌC ================");
            System.out.println("1. Hiển thị danh sách môn học");
            System.out.println("2. Thêm môn học mới (Có validate)");
            System.out.println("3. Xóa môn học theo mã code");
            System.out.println("4. Tìm kiếm môn học theo tên (Stream + Optional)");
            System.out.println("5. Lọc môn học theo tín chỉ (credits > 3)");
            System.out.println("0. Thoát");
            System.out.print("Mời chọn chức năng (0-5): ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên từ 0 đến 5!");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("\n--- DANH SÁCH MÔN HỌC HIỆN CÓ ---");
                    List<Subject> all = manager.getAllSubjects();
                    if (all.isEmpty()) {
                        System.out.println("Danh sách môn học đang trống.");
                    } else {
                        all.forEach(System.out::println);
                    }
                    break;

                case 2: // THÊM MỚI + XỬ LÝ NGOẠI LỆ SỐ TÍN CHỈ
                    System.out.print("Nhập mã môn học: ");
                    String code = scanner.nextLine().trim();

                    System.out.print("Nhập tên môn học: ");
                    String name = scanner.nextLine().trim();

                    int credits = 0;
                    try {
                        System.out.print("Nhập số tín chỉ: ");
                        credits = scanner.nextInt();
                        scanner.nextLine();

                        // Chặn điều kiện nghiệp vụ: âm hoặc > 10
                        if (credits <= 0 || credits > 10) {
                            throw new InvalidCreditsException("Lỗi: Số tín chỉ không hợp lệ (phải từ 1 đến 10)!");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Lỗi: Số tín chỉ nhập vào phải là một số nguyên hợp lệ!");
                        scanner.nextLine();
                        break;
                    } catch (InvalidCreditsException e) {
                        // Bắt ngoại lệ nghiệp vụ và hiển thị thông báo
                        System.out.println(e.getMessage());
                        break;
                    }

                    LocalDate startDate = null;
                    while (startDate == null) {
                        System.out.print("Nhập ngày bắt đầu (dd-MM-yyyy): ");
                        String dateStr = scanner.nextLine().trim();
                        try {
                            startDate = LocalDate.parse(dateStr, dateFormatter);
                        } catch (DateTimeParseException e) {
                            System.out.println("Lỗi: Sai định dạng ngày! Thử lại (Ví dụ: 25-05-2026).");
                        }
                    }

                    manager.addSubject(new Subject(code, name, credits, startDate));
                    System.out.println("-> Thêm môn học mới thành công!");
                    break;

                case 3:
                    System.out.print("Nhập mã môn học cần xóa: ");
                    String removeCode = scanner.nextLine().trim();
                    if (manager.removeSubject(removeCode)) {
                        System.out.println("-> Đã xóa môn học thành công khỏi hệ thống.");
                    } else {
                        System.out.println("Lỗi: Không tìm thấy mã môn học '" + removeCode + "' để xóa!");
                    }
                    break;

                case 4: // TÌM KIẾM STREAM + OPTIONAL
                    System.out.print("Nhập tên môn học cần tìm kiếm: ");
                    String searchName = scanner.nextLine().trim();
                    Optional<Subject> resultOpt = manager.searchByName(searchName);

                    if (resultOpt.isPresent()) {
                        System.out.println("-> Tìm thấy môn học: " + resultOpt.get());
                    } else {
                        System.out.println("Không có môn học phù hợp");
                    }
                    break;

                case 5: // LỌC CÁC MÔN CÓ CREDITS > 3
                    System.out.println("\n--- DANH SÁCH MÔN HỌC CÓ SỐ TÍN CHỈ > 3 ---");
                    List<Subject> filteredList = manager.filterHighCreditSubjects();
                    if (filteredList.isEmpty()) {
                        System.out.println("(Không có môn học nào có số tín chỉ lớn hơn 3)");
                    } else {
                        filteredList.forEach(System.out::println);
                    }
                    break;

                case 0:
                    System.out.println("Đã đóng hệ thống ứng dụng.");
                    break;

                default:
                    System.out.println("Chức năng không hợp lệ, vui lòng chọn từ 0 đến 5.");
            }
        }
        scanner.close();
    }
}
