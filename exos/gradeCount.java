package exos;

public class gradeCount {

/*Write a class, call it GradesCount, to read a list of grades from the keyboard (integer numbers in the range 0 to 100). Prompt the user with “Please enter a grade between 0 to 100 or -1 to quit: ” each time before reading the next integer. Store each grade in a A, B, C, D or F Vector as follows: 90 to 100 = A, 80 to 89 = B, 70 to 79 = C, 60 to 69 = D, and 0 to 59 = F. (Hint: You cannot store ints as Vector elements, but you can store Integers.)

Output the total number of grades entered, the number of A, B, C, D and F, and a list of the A’s.

For example, if the input is...

38

86

92

55

83

42

90

-1

then the output should be:

Total number of grades = 7

Number of A = 2

Number of B = 2

Number of C = 0

Number of D = 0

Number of F = 3

The A grades are: 92, 90 */

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        java.util.Vector<Integer> gradesA = new java.util.Vector<>();
        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;
        int totalGrades = 0;

        while (true) {
            System.out.print("Please enter a grade between 0 to 100 or -1 to quit: ");
            int grade = scanner.nextInt();
            if (grade == -1) {
                break;
            }
            if (grade < 0 || grade > 100) {
                System.out.println("Invalid grade. Please try again.");
                continue;
            }

            totalGrades++;
            if (grade >= 90) {
                countA++;
                gradesA.add(grade);
            } else if (grade >= 80) {
                countB++;
            } else if (grade >= 70) {
                countC++;
            } else if (grade >= 60) {
                countD++;
            } else {
                countF++;
            }
        }

        System.out.println("Total number of grades = " + totalGrades);
        System.out.println("Number of A = " + countA);
        System.out.println("Number of B = " + countB);
        System.out.println("Number of C = " + countC);
        System.out.println("Number of D = " + countD);
        System.out.println("Number of F = " + countF);
        System.out.print("The A grades are: ");
        for (int i = 0; i < gradesA.size(); i++) {
            System.out.print(gradesA.get(i));
            if (i < gradesA.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        scanner.close();
    }
}
