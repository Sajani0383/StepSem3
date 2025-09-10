import java.time.LocalDate;
import java.time.Period;
import java.util.*;
public final class ImmutableStudent {
    private final String studentId;
    private final String name;
    private final LocalDate birthDate;
    private final List<String> courses;
    private final Map<String, Double> grades;
    private final LocalDate graduationDate;
    public ImmutableStudent(String studentId, String name, LocalDate birthDate,
                            List<String> courses, Map<String, Double> grades, LocalDate graduationDate) {
        if (studentId == null || studentId.isEmpty()) throw new IllegalArgumentException("Invalid studentId");
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Invalid name");
        if (birthDate == null) throw new IllegalArgumentException("BirthDate cannot be null");
        if (courses == null) throw new IllegalArgumentException("Courses cannot be null");
        if (grades == null) throw new IllegalArgumentException("Grades cannot be null");
        this.studentId = studentId;
        this.name = name;
        this.birthDate = birthDate;
        this.courses = new ArrayList<>(courses); 
        this.grades = new HashMap<>(grades);
        this.graduationDate = graduationDate;
    }
    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public LocalDate getBirthDate() { return birthDate; }
    public List<String> getCourses() { return new ArrayList<>(courses); }
    public Map<String, Double> getGrades() { return new HashMap<>(grades); }
    public LocalDate getGraduationDate() { return graduationDate; }
    public int getAge() { return Period.between(birthDate, LocalDate.now()).getYears(); }
    public double getGPA() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0;
        for (double g : grades.values()) sum += g;
        return sum / grades.size();
    }
    public int getTotalCourses() { return courses.size(); }
    public boolean isGraduated() { return graduationDate != null; }
    public ImmutableStudent withGraduationDate(LocalDate date) {
        return new ImmutableStudent(studentId, name, birthDate, courses, grades, date);
    }
    public ImmutableStudent withAdditionalCourse(String course) {
        List<String> newCourses = new ArrayList<>(courses);
        newCourses.add(course);
        return new ImmutableStudent(studentId, name, birthDate, newCourses, grades, graduationDate);
    }
    public ImmutableStudent withGrade(String course, double grade) {
        Map<String, Double> newGrades = new HashMap<>(grades);
        newGrades.put(course, grade);
        return new ImmutableStudent(studentId, name, birthDate, courses, newGrades, graduationDate);
    }
    public ImmutableStudent withName(String newName) {
        return new ImmutableStudent(studentId, newName, birthDate, courses, grades, graduationDate);
    }
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ImmutableStudent)) return false;
        ImmutableStudent that = (ImmutableStudent) o;
        return Objects.equals(studentId, that.studentId) &&
                Objects.equals(name, that.name) &&
                Objects.equals(birthDate, that.birthDate) &&
                Objects.equals(courses, that.courses) &&
                Objects.equals(grades, that.grades) &&
                Objects.equals(graduationDate, that.graduationDate);
    }
    public int hashCode() { return Objects.hash(studentId, name, birthDate, courses, grades, graduationDate); }
    public String toString() {
        return "ImmutableStudent{" +
                "id='" + studentId + '\'' +
                ", name='" + name + '\'' +
                ", birthDate=" + birthDate +
                ", courses=" + courses +
                ", grades=" + grades +
                ", graduationDate=" + graduationDate +
                '}';
    }
    public static class Builder {
        private String studentId;
        private String name;
        private LocalDate birthDate;
        private List<String> courses = new ArrayList<>();
        private Map<String, Double> grades = new HashMap<>();
        private LocalDate graduationDate;
        public Builder setStudentId(String id) { this.studentId = id; return this; }
        public Builder setName(String name) { this.name = name; return this; }
        public Builder setBirthDate(LocalDate date) { this.birthDate = date; return this; }
        public Builder setCourses(List<String> courses) { this.courses = new ArrayList<>(courses); return this; }
        public Builder setGrades(Map<String, Double> grades) { this.grades = new HashMap<>(grades); return this; }
        public Builder setGraduationDate(LocalDate date) { this.graduationDate = date; return this; }
        public ImmutableStudent build() {
            return new ImmutableStudent(studentId, name, birthDate, courses, grades, graduationDate);
        }
    }
    public static ImmutableStudent createBasicStudent(String id, String name, LocalDate birthDate) {
        return new ImmutableStudent(id, name, birthDate, new ArrayList<>(), new HashMap<>(), null);
    }
    public static ImmutableStudent createGraduatedStudent(String id, String name, LocalDate birthDate, LocalDate gradDate) {
        return new ImmutableStudent(id, name, birthDate, new ArrayList<>(), new HashMap<>(), gradDate);
    public static void main(String[] args) {
        List<String> courses = new ArrayList<>(Arrays.asList("Math", "Science"));
        Map<String, Double> grades = new HashMap<>();
        grades.put("Math", 95.0);
        grades.put("Science", 87.0);
        ImmutableStudent s1 = new ImmutableStudent("S001", "Alice", LocalDate.of(2000, 5, 10), courses, grades, null);
        courses.add("HackedCourse");
        grades.put("HackedCourse", 0.0);
        System.out.println("Student after external modification attempt: " + s1);
        List<String> returnedCourses = s1.getCourses();
        returnedCourses.add("FakeCourse");
        System.out.println("After modifying returned courses: " + s1);
        ImmutableStudent s2 = s1.withAdditionalCourse("Physics");
        ImmutableStudent s3 = s2.withGrade("Physics", 92.0);
        ImmutableStudent s4 = s3.withGraduationDate(LocalDate.now());
        System.out.println("Original student: " + s1);
        System.out.println("New modified student: " + s4);
        ImmutableStudent s5 = new Builder()
                .setStudentId("S002")
                .setName("Bob")
                .setBirthDate(LocalDate.of(1999, 3, 15))
                .setCourses(Arrays.asList("History", "English"))
                .setGrades(Map.of("History", 88.0, "English", 90.0))
                .build();
        System.out.println("Student built using Builder: " + s5);
        Set<ImmutableStudent> set = new HashSet<>();
        set.add(s1);
        set.add(s1.withName("Alice New"));
        System.out.println("Set of students: " + set);
        System.out.println("Age of s1: " + s1.getAge() + ", GPA: " + s1.getGPA() + ", Total Courses: " + s1.getTotalCourses());
    }
}
