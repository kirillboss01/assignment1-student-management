public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name must not be empty.");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor must not be empty.");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Array size must be positive.");
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getCapacity() {
        return students.length;
    }

    public boolean addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add a null student.");
            return false;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of bounds (0-" + (students.length - 1) + ").");
            return false;
        }
        if (students[index] != null) {
            System.out.println("Error: position " + index + " is already occupied.");
            return false;
        }
        students[index] = s;
        return true;
    }

    public int enrolledCount() {
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                count++;
            }
        }
        return count;
    }

    public double courseAverageGPA() {
        int count = 0;
        double sum = 0.0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null && (best == null || students[i].getCredits() > best.getCredits())) {
                best = students[i];
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Course{name='").append(courseName)
          .append("', instructor='").append(instructor)
          .append("', enrolled=").append(enrolledCount())
          .append("/").append(students.length)
          .append(", averageGPA=").append(String.format("%.2f", courseAverageGPA()))
          .append("}");
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sb.append("\n  [").append(i).append("] ").append(students[i].getName());
            }
        }
        return sb.toString();
    }
}
