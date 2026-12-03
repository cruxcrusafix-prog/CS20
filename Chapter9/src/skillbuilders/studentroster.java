package skillbuilders;


import java.util.Arrays;
import java.util.Scanner;

public class studentroster {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students in the class: ");
        String input = scanner.nextLine();
        int numStudents = Integer.parseInt(input);

        String[] students = new String[numStudents];

        for (int i = 0; i < numStudents; i++) {
            System.out.print("Enter name for student " + (i + 1) + ": ");
            students[i] = scanner.nextLine();
        }

        Arrays.sort(students, String.CASE_INSENSITIVE_ORDER);

        System.out.println("\nStudent Roster");
        for (String student : students) {
            System.out.println(student);
        }

        scanner.close();
    }
{}
	
		
		
		
		
		
		
		
		
		
}

