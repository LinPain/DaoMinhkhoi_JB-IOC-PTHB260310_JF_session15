package bai1;

import java.util.ArrayList;
import java.util.List;

public class MovieManager<T extends Movie> {
    private List<T> movieList;

    public MovieManager() {
        this.movieList = new ArrayList<>();
    }

    // Thêm phim
    public void addMovie(T movie) {
        movieList.add(movie);
    }

    // Xóa phim theo ID
    public boolean removeMovie(String id) {
        for (T movie : movieList) {
            if (movie.getId().equals(id)) {
                movieList.remove(movie);
                return true;
            }
        }
        return false;
    }

    // Lấy thông tin phim theo ID (phục vụ chức năng sửa)
    public T getMovieById(String id) {
        for (T movie : movieList) {
            if (movie.getId().equals(id)) {
                return movie;
            }
        }
        return null;
    }

    // Lấy toàn bộ danh sách phim
    public List<T> getAllMovies() {
        return movieList;
    }

    // Tìm kiếm phim gần đúng theo tên (không phân biệt hoa thường)
    public List<T> searchByTitle(String title) {
        List<T> result = new ArrayList<>();
        for (T movie : movieList) {
            if (movie.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(movie);
            }
        }
        return result;
    }

    // Lọc phim theo điểm rating tối thiểu
    public List<T> filterByRating(double minRating) {
        List<T> result = new ArrayList<>();
        for (T movie : movieList) {
            if (movie.getRating() > minRating) {
                result.add(movie);
            }
        }
        return result;
    }
}