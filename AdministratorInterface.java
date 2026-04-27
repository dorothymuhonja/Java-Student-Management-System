import java.util.Scanner;

public class AdministratorInterface {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = -1;

        while (choice != 4) {
            System.out.println("\n --Admin Menu--");
            System.out.println("1. Add New Student");
            System.out.println("2. Update Student Info");
            System.out.println("3. View Student Details");
            System.out.println("4. Exit");
            System.out.println("Select an option: ");

            try {
                choice = Integer.parseInt(input.nextLine());

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter Name: ");
                        String name = input.nextLine();
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(input.nextLine());
                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(input.nextLine());
                        System.out.print("Enter Grade: ");
                        String grade = input.nextLine();
                        StudentManagement.addStudent(name, id, age, grade);
                    }

                    case 2 -> {
                        System.out.print("Enter Student ID to update: ");
                        int uid = Integer.parseInt(input.nextLine());
                        System.out.print("Enter New Name: ");
                        String nName = input.nextLine();
                        System.out.print("Enter New Age: ");
                        int nAge = Integer.parseInt(input.nextLine());
                        System.out.print("Enter New Grade: ");
                        String nGrade = input.nextLine();
                        StudentManagement.updateStudent(uid, nName, nAge, nGrade);
                    }

                    case 3 -> {
                        System.out.print("Enter Student ID to view: ");
                        int vid = Integer.parseInt(input.nextLine());
                        StudentManagement.viewStudent(vid);
                    }

                    case 4 -> System.out.println("Exiting System...");

                    default -> System.out.println("Invalid option. Try again.");



                }
                

            } 
            
            catch (NumberFormatException e) {
                System.out.println("Error. Please enter a valid numerical value.");
            }

        } 
        input.close();
        
    }
    
    
}
