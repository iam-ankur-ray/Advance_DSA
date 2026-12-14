package collectionFramework;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PracticeCollection {
    public static void main(String[] args) {
        Student ankur = new Student("Ankur Ray", 06, 98, "12th");
        Student priye = new Student("Priya Yadav", 29, 97, "11th");
        Student ashu = new Student("Ashu Ray", 05, 79, "9th");
        Student sneha = new Student("Sneha", 24, 65, "10th");

        List<Student> students = new ArrayList<>();
        students.add(ankur);
        students.add(priye);
        students.add(sneha);
        students.add(ashu);

        // All student with marks greater than 96
        students.stream().filter(student -> student.getScore() > 96)
                .sorted(Comparator.comparing(Student::getScore).reversed())
                .map(Student::getName)
                .forEach(System.out::println);

        double averageOfTwoClass = students.stream()
                .filter(s -> s.getClassNumber().equals("11th") || s.getClassNumber().equals("12th"))
                .mapToInt(Student::getScore)
                .average().orElse(0.0);

        System.out.println(averageOfTwoClass);
    }

    static class Student {

        @Override
        public String toString() {
            return "Student{" +
                    "name='" + name + '\'' +
                    ", rollNumber=" + rollNumber +
                    ", score=" + score +
                    ", classNumber='" + classNumber + '\'' +
                    '}';
        }

        String name;
        int rollNumber;
        int score;
        String classNumber;

        public Student(String name, int rollNumber, int score, String classNumber) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.score = score;
            this.classNumber = classNumber;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getRollNumber() {
            return rollNumber;
        }

        public void setRollNumber(int rollNumber) {
            this.rollNumber = rollNumber;
        }

        public int getScore() {
            return score;
        }

        public void setScore(int score) {
            this.score = score;
        }

        public String getClassNumber() {
            return classNumber;
        }

        public void setClassNumber(String classNumber) {
            this.classNumber = classNumber;
        }

    }

}
