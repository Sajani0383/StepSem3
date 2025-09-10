class Subject {
    private String subjectCode;
    private String subjectName;
    private int maxMarks;
    private int passMarks;
    public Subject(String subjectCode, String subjectName, int maxMarks, int passMarks) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.maxMarks = maxMarks;
        this.passMarks = passMarks;
    }
    public String getSubjectName() {
        return subjectName;
    }
    public int getPassMarks() {
        return passMarks;
    }
    public int getMaxMarks() {
        return maxMarks;
    }
}
class Student {
    private String studentId;
    private String studentName;
    private int grade;
    private double[] marks;
    private double totalMarks;
    private double percentage;
    public Student(String studentId, String studentName, int grade, int subjectsCount) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.grade = grade;
        this.marks = new double[subjectsCount];
        this.totalMarks = 0;
        this.percentage = 0;
    }
    public void setMarks(int index, double mark) {
        marks[index] = mark;
    }
    public void calculateTotal() {
        totalMarks = 0;
        for (double m : marks) {
            totalMarks += m;
        }
    }
    public void calculatePercentage(int totalSubjects, int maxMarks) {
        percentage = (totalMarks / (totalSubjects * maxMarks)) * 100;
    }
    public boolean isPass(Subject[] subjects) {
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < subjects[i].getPassMarks()) return false;
        }
        return true;
    }
    public void displayResult(Subject[] subjects) {
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + studentName);
        System.out.println("Grade      : " + grade);
        for (int i = 0; i < subjects.length; i++) {
            System.out.println(subjects[i].getSubjectName() + " : " + marks[i]);
        }
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage : " + percentage + "%");
        System.out.println("Result     : " + (isPass(subjects) ? "Pass" : "Fail"));
        System.out.println("-------------------------------");
    }
    public double getPercentage() {
        return percentage;
    }
    public String getStudentName() {
        return studentName;
    }
    public static Student getTopStudent(Student[] students) {
        Student top = students[0];
        for (Student s : students) {
            if (s.getPercentage() > top.getPercentage()) {
                top = s;
            }
        }
        return top;
    }
    public static double getClassAverage(Student[] students) {
        double sum = 0;
        for (Student s : students) {
            sum += s.getPercentage();
        }
        return sum / students.length;
    }
    public static double getPassPercentage(Student[] students, Subject[] subjects) {
        int passCount = 0;
        for (Student s : students) {
            if (s.isPass(subjects)) passCount++;
        }
        return (passCount * 100.0) / students.length;
    }
}
class Teacher {
    private String teacherId;
    private String teacherName;
    private String subject;
    private int studentsHandled;
    private static int totalTeachers = 0;
    public Teacher(String teacherId, String teacherName, String subject) {
        this.teacherId = teacherId;
        this.teacherName = teacherName;
        this.subject = subject;
        this.studentsHandled = 0;
        totalTeachers++;
    }
    public void assignGrades(Student student, Subject subject, double marks, int subjectIndex) {
        student.setMarks(subjectIndex, marks);
        studentsHandled++;
    }
    public void displayTeacherInfo() {
        System.out.println("Teacher ID : " + teacherId);
        System.out.println("Name       : " + teacherName);
        System.out.println("Subject    : " + subject);
        System.out.println("Students   : " + studentsHandled);
        System.out.println("-------------------------------");
    }
    public static int getTotalTeachers() {
        return totalTeachers;
    }
}
public class SchoolManagement {
    public static void main(String[] args) {
        Subject[] subjects = {
            new Subject("S01", "Math", 100, 35),
            new Subject("S02", "Science", 100, 35),
            new Subject("S03", "English", 100, 35),
            new Subject("S04", "History", 100, 35),
            new Subject("S05", "Computer", 100, 35)
        };
        Student[] students = {
            new Student("ST01", "Alice", 10, subjects.length),
            new Student("ST02", "Bob", 10, subjects.length),
            new Student("ST03", "Charlie", 10, subjects.length)
        };
        Teacher t1 = new Teacher("T01", "Mr. Smith", "Math");
        Teacher t2 = new Teacher("T02", "Ms. Johnson", "Science");
        t1.assignGrades(students[0], subjects[0], 90, 0);
        t1.assignGrades(students[1], subjects[0], 70, 0);
        t1.assignGrades(students[2], subjects[0], 40, 0);
        t2.assignGrades(students[0], subjects[1], 80, 1);
        t2.assignGrades(students[1], subjects[1], 60, 1);
        t2.assignGrades(students[2], subjects[1], 30, 1);
        students[0].setMarks(2, 85);
        students[0].setMarks(3, 75);
        students[0].setMarks(4, 95);
        students[1].setMarks(2, 65);
        students[1].setMarks(3, 70);
        students[1].setMarks(4, 80);
        students[2].setMarks(2, 50);
        students[2].setMarks(3, 45);
        students[2].setMarks(4, 55);
        for (Student s : students) {
            s.calculateTotal();
            s.calculatePercentage(subjects.length, 100);
            s.displayResult(subjects);
        }
        t1.displayTeacherInfo();
        t2.displayTeacherInfo();
        System.out.println("Top Student   : " + Student.getTopStudent(students).getStudentName());
        System.out.println("Class Average : " + Student.getClassAverage(students));
        System.out.println("Pass %        : " + Student.getPassPercentage(students, subjects));
        System.out.println("Total Teachers: " + Teacher.getTotalTeachers());
    }
}
