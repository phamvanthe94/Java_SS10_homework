package SS10_ex04;

import java.util.ArrayList;

public class AttendanceManager implements IManager<Student> {
    private ArrayList<Student> students = new ArrayList<>();

    @Override
    public void add(Student item) {
        students.add(item);
        System.out.println("Đã thêm sinh viên!");
    }

    @Override
    public void update(int index, Student item) {
        if (index >= 0 && index < students.size()) {
            students.set(index, item);
            System.out.println("Đã cập nhật sinh viên thành công!");
        } else {
            System.err.println("Vị trí không hợp lệ!!");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < students.size()) {
            students.remove(index);
            System.out.println("Đã xóa sinh viên thành công !");
        } else {
            System.err.println("Vị trí không hợp lệ !");
        }

    }

    @Override
    public void display() {
        if (students.isEmpty()) {
            System.out.println("Danh sách trống !");
        } else {
            System.out.println("Danh sách sinh viên :");
            for (Student student : students) {
                System.out.println(student);
                System.out.println("=================");
            }
        }

    }

}
