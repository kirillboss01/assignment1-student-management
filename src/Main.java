public class Main {

  public static Student getTopStudent(Student[] arr) {
    if (arr == null || arr.length == 0) {
      return null;
    }
    Student top = null;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] != null && (top == null || arr[i].getGpa() > top.getGpa())) {
        top = arr[i];
      }
    }
    return top;
  }

  public static int countHonors(Student[] arr) {
    int count = 0;
    if (arr == null) {
      return 0;
    }
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] != null && arr[i].isHonors()) {
        count++;
      }
    }
    return count;
  }

  public static int totalCredits(Student[] arr) {
    int total = 0;
    if (arr == null) {
      return 0;
    }
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] != null) {
        total += arr[i].getCredits();
      }
    }
    return total;
  }

  public static void main(String[] args) {
    Student s1 = new Student("Aigerim Nurlanova", "S1001", "Computer Science");
    Student s2 = new Student("Daniyar Kassymov", "S1002", "Software Engineering");
    Student s3 = new Student("Madina Abenova", "S1003", "Data Science");
    Student s4 = new Student("Timur Serikov", "S1004", "Cybersecurity");
    Student s5 = new Student("Aruzhan Bekova", "S1005", "Computer Science");

    s1.updateGPA(3.8);
    s1.addCredits(45);
    s2.updateGPA(3.2);
    s2.addCredits(38);
    s3.updateGPA(3.6);
    s3.addCredits(50);
    s4.updateGPA(2.9);
    s4.addCredits(30);
    s5.updateGPA(3.9);
    s5.addCredits(42);

    System.out.println("=== Students ===");
    System.out.println(s1);
    System.out.println(s2);
    System.out.println(s3);
    System.out.println(s4);
    System.out.println(s5);

    System.out.println("\n=== Error handling demo ===");
    try {
      s1.updateGPA(5.0);
    } catch (IllegalArgumentException e) {
      System.out.println("Caught: " + e.getMessage());
    }
    try {
      s2.addCredits(-3);
    } catch (IllegalArgumentException e) {
      System.out.println("Caught: " + e.getMessage());
    }

    Course course = new Course("Object-Oriented Programming", "Dr. Smith", 5);
    course.addStudent(s1, 0);
    course.addStudent(s2, 1);
    course.addStudent(s3, 2);
    course.addStudent(s4, 3);
    course.addStudent(s5, 4);
    course.addStudent(s1, 7);
    course.addStudent(s2, 0);

    System.out.println("\n=== Course ===");
    System.out.println(course);
    System.out.println("Highest-credit student: " + course.highestCreditStudent().getName());
    System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());

    Student[] all = {s1, s2, s3, s4, s5};

    System.out.println("\n=== Array processing ===");
    Student top = getTopStudent(all);
    System.out.println("Top student by GPA: " + top.getName() + " (" + top.getGpa() + ")");
    System.out.println("Honors students: " + countHonors(all));
    System.out.println("Total credits: " + totalCredits(all));
  }
}