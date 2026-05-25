package bai2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Subject {
    private String code;
    private String name;
    private int credits;
    private LocalDate startDate;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Subject(String code, String name, int credits, LocalDate startDate) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.startDate = startDate;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public int getCredits() { return credits; }
    public LocalDate getStartDate() { return startDate; }

    @Override
    public String toString() {
        return String.format("Mã môn: %-8s | Tên môn: %-25s | Số tín chỉ: %-3d | Ngày bắt đầu: %s",
                code, name, credits, (startDate != null ? startDate.format(formatter) : "Chưa xếp lịch"));
    }
}
