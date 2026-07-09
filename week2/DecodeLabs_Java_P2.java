import java.util.Scanner;

public class DecodeLabs_Java_P2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char playAgain;

        do {

            System.out.println("====================================");
            System.out.println("      STUDENT GRADE CALCULATOR");
            System.out.println("====================================");

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            int subjects;

            while (true) {
                System.out.print("Enter Number of Subjects: ");

                if (sc.hasNextInt()) {
                    subjects = sc.nextInt();

                    if (subjects > 0)
                        break;
                    else
                        System.out.println("Number of subjects must be greater than 0.");
                } else {
                    System.out.println("Invalid Input!");
                    sc.next();
                }
            }

            int totalMarks = 0;

            for (int i = 1; i <= subjects; i++) {

                while (true) {

                    System.out.print("Enter Marks for Subject " + i + " (0-100): ");

                    if (sc.hasNextInt()) {

                        int marks = sc.nextInt();

                        if (marks >= 0 && marks <= 100) {
                            totalMarks += marks;
                            break;
                        } else {
                            System.out.println("Marks should be between 0 and 100.");
                        }

                    } else {
                        System.out.println("Invalid Input! Enter numbers only.");
                        sc.next();
                    }

                }

            }

            double percentage = (double) totalMarks / subjects;

            String grade;

            if (percentage >= 90)
                grade = "A";
            else if (percentage >= 80)
                grade = "B";
            else if (percentage >= 70)
                grade = "C";
            else if (percentage >= 60)
                grade = "D";
            else
                grade = "F";

            String result;

            if (percentage >= 35)
                result = "PASS";
            else
                result = "FAIL";

            System.out.println("\n========== RESULT ==========");
            System.out.println("Student Name : " + name);
            System.out.println("Subjects     : " + subjects);
            System.out.println("Total Marks  : " + totalMarks);
            System.out.printf("Percentage   : %.2f%%\n", percentage);
            System.out.println("Grade        : " + grade);
            System.out.println("Result       : " + result);

            if (grade.equals("A"))
                System.out.println("Outstanding Performance!");
            else if (grade.equals("B"))
                System.out.println("Very Good!");
            else if (grade.equals("C"))
                System.out.println("Good Job!");
            else if (grade.equals("D"))
                System.out.println("Need Improvement.");
            else
                System.out.println("Better Luck Next Time.");

            sc.nextLine();

            System.out.print("\nCalculate Another Student? (Y/N): ");
            playAgain = sc.nextLine().charAt(0);

            System.out.println();

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("Thank you for using Student Grade Calculator!");

        sc.close();
    }
}