//import java.util.Arrays;
//import java.util.OptionalInt;
//import java.util.Random;
//
//public class Main {
//
//    public static void main(String[] args) {
//
//        int[] numbers = new Random()
//                .ints(10, 1, 101)
//                .toArray();
//
//        System.out.println("Array elements:");
//        Arrays.stream(numbers)
//                .forEach(n -> System.out.print(n + " "));
//
//        System.out.println();
//
//        OptionalInt min = Arrays.stream(numbers).min();
//
//        OptionalInt max = Arrays.stream(numbers).max();
//
//        System.out.println("Minimum value: " + min.getAsInt());
//        System.out.println("Maximum value: " + max.getAsInt());
//    }
//}

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> students =
                StudentFileReader.loadStudents("studentsEN.txt");

        System.out.println("Students with grade 5:");
        students.stream()
                .filter(s -> s.getScore() == 5)
                .forEach(System.out::println);

        double average = students.stream()
                .mapToInt(Student::getScore)
                .average()
                .orElse(0);

        System.out.println("\nAverage grade: " + average);

        long countOfFives = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();

        System.out.println("Number of students with grade 5: " + countOfFives);
    }
}