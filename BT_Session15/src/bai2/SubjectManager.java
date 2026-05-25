package bai2;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SubjectManager<T extends Subject> {
    private List<T> subjectList;

    public SubjectManager() {
        this.subjectList = new ArrayList<>();
    }

    // Thêm môn học
    public void addSubject(T subject) {
        subjectList.add(subject);
    }

    // Xóa môn học theo code
    public boolean removeSubject(String code) {
        Optional<T> subjectToRemove = subjectList.stream()
                .filter(sub -> sub.getCode().equalsIgnoreCase(code))
                .findFirst();

        if (subjectToRemove.isPresent()) {
            subjectList.remove(subjectToRemove.get());
            return true;
        }
        return false;
    }

    // Lấy tất cả danh sách
    public List<T> getAllSubjects() {
        return subjectList;
    }

    // Sử dụng Stream + Optional để tìm kiếm theo name theo đúng yêu cầu
    public Optional<T> searchByName(String name) {
        return subjectList.stream()
                .filter(sub -> sub.getName().toLowerCase().contains(name.toLowerCase()))
                .findFirst();
    }

    // Lọc các môn học có credits > 3 bằng Stream
    public List<T> filterHighCreditSubjects() {
        return subjectList.stream()
                .filter(sub -> sub.getCredits() > 3)
                .collect(Collectors.toList());
    }
}
