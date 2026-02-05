import java.util.Arrays;

public class GradeManager {

    private int[] grades;
    private int count;

    // Constructor
    public GradeManager(int maxSize) {

        if (maxSize <= 0) {
            throw new IllegalArgumentException("Size must be greater than 0!");
        }

        grades = new int[maxSize];
        count = 0;
    }

    // Add grade
    public void addGrade(int grade) {

        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100!");
        }

        if (count == grades.length) {
            throw new IllegalArgumentException("All grades are already added!");
        }

        grades[count] = grade;
        count++;

        System.out.println("Grade added (" + count + "/" + grades.length + ")");
    }

    // Sort
    public void sortGrades() {

        int[] temp = Arrays.copyOf(grades, count);
        Arrays.sort(temp);

        for (int i = 0; i < count; i++) {
            grades[i] = temp[i];
        }

        System.out.println("Grades sorted.");
    }

    // Search
    public int searchGrade(int grade) {

        for (int i = 0; i < count; i++) {

            if (grades[i] == grade) {
                return i;
            }
        }

        return -1;
    }

    // Average
    public double getAverage() {

        if (count == 0) {
            throw new IllegalArgumentException("No grades added yet!");
        }

        int sum = 0;

        for (int i = 0; i < count; i++) {
            sum += grades[i];
        }

        return (double) sum / count;
    }

    // Highest
    public int getHighest() {

        if (count == 0) {
            throw new IllegalArgumentException("No grades available!");
        }

        int max = grades[0];

        for (int i = 1; i < count; i++) {

            if (grades[i] > max) {
                max = grades[i];
            }
        }

        return max;
    }

    // Lowest
    public int getLowest() {

        if (count == 0) {
            throw new IllegalArgumentException("No grades available!");
        }

        int min = grades[0];

        for (int i = 1; i < count; i++) {

            if (grades[i] < min) {
                min = grades[i];
            }
        }

        return min;
    }

    // Get by index (Exception + finally)
    public int getGradeByIndex(int index) {

        try {

            return grades[index];

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Error: Invalid index!");
            return -1;

        } finally {

            System.out.println("Index checked.");
        }
    }

    // Display
    public void displayGrades() {

        if (count == 0) {
            System.out.println("No grades yet.");
            return;
        }

        System.out.print("Grades: ");

        for (int i = 0; i < count; i++) {
            System.out.print(grades[i] + " ");
        }

        System.out.println();
    }

    // Check if full
    public boolean isFull() {
        return count == grades.length;
    }

    // Get max size
    public int getMaxSize() {
        return grades.length;
    }

    // Get count
    public int getCount() {
        return count;
    }
}
