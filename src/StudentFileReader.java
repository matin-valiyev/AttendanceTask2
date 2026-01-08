import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentFileReader {

    public static ArrayList<Student> loadStudents(String fileName) {
        ArrayList<Student> students = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File(fileName))) {

            while (scanner.hasNext()) {
                String name = scanner.next();
                String surname = scanner.next();
                int score = scanner.nextInt();

                students.add(new Student(name, surname, score));
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        }

        return students;
    }
}