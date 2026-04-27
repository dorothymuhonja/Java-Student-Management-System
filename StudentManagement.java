// ── StudentManagement.java ────────────────────────────────────────────────────
public class StudentManagement {
    private static Student[] studentList  = new Student[100];
    private static int totalStudents = 0;

    public static void addStudent(String name, int id, int age, String grade) {
        if (totalStudents < studentList.length) {
            studentList[totalStudents] = new Student(name, id, age, grade);
            totalStudents++;
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Error: System storage full.");
        }
    }

    public static void updateStudent(int id, String newName, int newAge, String newGrade) {
        for (int i = 0; i < totalStudents; i++) {
            if (studentList[i].getId() == id) {
                if (newName != null && !newName.trim().isEmpty()) studentList[i].setName(newName);
                if (newAge > 0) studentList[i].setAge(newAge);
                if (newGrade != null && !newGrade.trim().isEmpty()) studentList[i].setGrade(newGrade);
                System.out.println("Student details updated successfully.");
                return;
            }
        }
        System.out.println("Error: Student with ID " + id + " not found.");
    }

    public static void viewStudent(int id) {
        for (int i = 0; i < totalStudents; i++) {
            if (studentList[i].getId() == id) {
                System.out.println("\n--Student Details--");
                System.out.println(studentList[i].toString());
                return;
            }
        }
        System.out.println("Error: Student with ID " + id + " not found.");
    }
}