package StudentDAO;

public class Main {

    public static void main(String[] args) {

        StudentDAO studentDao =
                new StudentDAO();

        studentDao.insertStudent(5, "Alice", 22);
    }
}
