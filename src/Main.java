import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter maximum number of grades: ");
        int max = input.nextInt();

        GradeManager manager;

        try {
            manager = new GradeManager(max);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        int choice;

        do {

            System.out.println("\n===== GRADE MANAGER =====");
            System.out.println("1. Add Grade");
            System.out.println("2. View Grades");
            System.out.println("3. Sort Grades");
            System.out.println("4. Search Grade");
            System.out.println("5. Average");
            System.out.println("6. Highest");
            System.out.println("7. Lowest");
            System.out.println("8. Get by Index");
            System.out.println("9. Exit");

            System.out.print("Choose: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:

                    if (manager.isFull()) {
                        System.out.println("All grades entered (" +
                                manager.getMaxSize() + ").");
                        break;
                    }

                    try {

                        System.out.print("Enter grade: ");
                        int g = input.nextInt();

                        manager.addGrade(g);

                    } catch (IllegalArgumentException e) {

                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case 2:

                    manager.displayGrades();
                    break;

                case 3:

                    manager.sortGrades();
                    break;

                case 4:

                    System.out.print("Enter grade to search: ");
                    int s = input.nextInt();

                    int index = manager.searchGrade(s);

                    if (index != -1) {
                        System.out.println("Found at index: " + index);
                    } else {
                        System.out.println("Not found.");
                    }

                    break;

                case 5:

                    try {

                        System.out.println("Average grade: " +
                                manager.getAverage());

                    } catch (IllegalArgumentException e) {

                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case 6:

                    try {

                        System.out.println("Highest grade: " +
                                manager.getHighest());

                    } catch (IllegalArgumentException e) {

                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case 7:

                    try {

                        System.out.println("Lowest grade: " +
                                manager.getLowest());

                    } catch (IllegalArgumentException e) {

                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case 8:

                    System.out.print("Enter index: ");
                    int i = input.nextInt();

                    int val = manager.getGradeByIndex(i);

                    if (val != -1) {
                        System.out.println("Grade: " + val);
                    }

                    break;

                case 9:

                    System.out.println("Goodbye!");
                    break;

                default:

                    System.out.println("Invalid option!");
            }

        } while (choice != 9);

        input.close();
    }
}
