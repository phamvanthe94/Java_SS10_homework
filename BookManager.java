package SS10_ex02;

import java.util.HashMap;
import java.util.Scanner;

public class BookManager {
    private HashMap<String, Book> books = new HashMap<>();

    public void addBook(Scanner scanner, Book book) {
        try {
            System.out.println("Nhập tên sách :");
            String title = scanner.nextLine();
            System.out.println("Nhập tên tác giả :");
            String author = scanner.nextLine();
            System.out.println("Nhập năm xuất bản :");
            int year = Integer.parseInt(scanner.nextLine());
            books.put(title.toLowerCase(), book);
            System.out.println("Thêm sách thành công !");

        } catch (NumberFormatException e) {
            System.err.println("Năm xuất bản phải là số ! Vui lòng nhập lại !");
        } catch (Exception e) {
            System.err.println("Có lỗi rồi bạn ơi ! pi pò pi pò");
        }
    }

    public void searchBook(Scanner scanner, Book book) {
        System.out.println("Nhập tên sách cần tìm :");
        String title = scanner.nextLine();
        if (book != null) {
            System.out.println("Tìm thấy sách :" + book.getTitle().toLowerCase());
        } else {
            System.err.println("Không tìm thấy sách");
        }
    }

    public void showAllBooks() {
        if (books.isEmpty()) {
            System.err.println("Danh sách trống !");
        } else {
            for (Book book : books.values()) {
                System.out.println(book);
            }
        }
    }


}
