package pngedu.model;

import java.util.ArrayList;
import java.util.List;

public class DataStore {

    private static final List<Student> students = new ArrayList<>();
    private static final List<Course> courses = new ArrayList<>();
    private static final List<Lecturer> lecturers = new ArrayList<>();

    static {
        // Sample lecturers
        Lecturer l1 = new Lecturer("L001", "Dr. Peter Wara", 45, "Male", "LEC001", "Computer Science");
        Lecturer l2 = new Lecturer("L002", "Prof. Maria Kawa", 50, "Female", "LEC002", "Electrical Engineering");
        Lecturer l3 = new Lecturer("L003", "Mr. James Talo", 38, "Male", "LEC003", "Business Management");
        lecturers.add(l1);
        lecturers.add(l2);
        lecturers.add(l3);

        // Sample courses with assigned lecturers
        Course c1 = new Course("CS101", "Introduction to Computer Science", 3, l1);
        Course c2 = new Course("EE201", "Circuit Analysis", 4, l2);
        Course c3 = new Course("BM301", "Business Ethics", 2, l3);
        courses.add(c1);
        courses.add(c2);
        courses.add(c3);

        // Sample students
        Student s1 = new Student("S001", "Alice Kapana", 20, "Female", "ST001", "Computer Science");
        Student s2 = new Student("S002", "John Wera", 22, "Male", "ST002", "Electrical Engineering");
        Student s3 = new Student("S003", "Mary Lani", 19, "Female", "ST003", "Business Management");
        students.add(s1);
        students.add(s2);
        students.add(s3);

        // Sample grades
        s1.addGrade(new Grade(c1, 85));
        s1.addGrade(new Grade(c3, 90));
        s2.addGrade(new Grade(c2, 78));
    }

    // Students
    public static List<Student> getAllStudents() { return students; }
    public static void addStudent(Student student) { students.add(student); }

    // Courses
    public static List<Course> getAllCourses() { return courses; }
    public static void addCourse(Course course) { courses.add(course); }

    // Lecturers
    public static List<Lecturer> getAllLecturers() { return lecturers; }
    public static void addLecturer(Lecturer lecturer) { lecturers.add(lecturer); }

    // Optional search methods
    public static Student findStudentByNumber(String studentNo) {
        return students.stream().filter(s -> s.getStudentNumber().equals(studentNo)).findFirst().orElse(null);
    }

    public static Course findCourseByCode(String code) {
        return courses.stream().filter(c -> c.getCode().equals(code)).findFirst().orElse(null);
    }

    public static Lecturer findLecturerById(String id) {
        return lecturers.stream().filter(l -> l.getLecturerId().equals(id)).findFirst().orElse(null);
    }
}