import java.util.Scanner;

public class Main {


    public static void readData(String students[], int grades[][], Scanner input) {

        for (int i = 0; i < students.length; i++) {

            System.out.print("Enter student name: ");
            students[i] = input.nextLine();


            for (int j = 0; j < 3; j++) {

                System.out.print("Enter grade for subject " + (j + 1) + ": ");
                int grade = input.nextInt();


                while (grade < 0 || grade > 100) {

                    System.out.println("Invalid grade.");
                    System.out.print("Enter grade again: ");
                    grade = input.nextInt();

                }


                grades[i][j] = grade;

            }

            input.nextLine();

        }

    }



    public static void showMenu() {

        System.out.println("\n===== Student Grade Management =====");
        System.out.println("1. Show All Students names");
        System.out.println("2. Show all Students grades in each subject");
        System.out.println("3. Search Student by name");
        System.out.println("4. Count Passed Students");
        System.out.println("5. Display average for each subject");
        System.out.println("6. Display highest grade in each subject");
        System.out.println("0. Exit");

        System.out.print("Enter choice: ");

    }



    public static void displayNames(String students[]) {

        System.out.println("\nStudents Names:");

        for (int i = 0; i < students.length; i++) {

            System.out.println((i + 1) + ". " + students[i]);

        }

    }



    public static void displayData(String students[], int grades[][]) {


        for (int i = 0; i < students.length; i++) {


            System.out.println("\nStudent Name: " + students[i]);

            System.out.println("Grades:");

            for (int j = 0; j < 3; j++) {


                System.out.println(
                        "Subject " + (j + 1) +
                                ": " + grades[i][j] +
                                " (" + getLetterGrade(grades[i][j]) + ")"
                );


            }

            System.out.println("-------------------");

        }

    }



    public static void searchStudent(String students[], int grades[][], Scanner input) {


        System.out.print("Enter student name: ");
        String name = input.nextLine();


        boolean found = false;


        for (int i = 0; i < students.length; i++) {


            if (students[i].equalsIgnoreCase(name)) {


                System.out.println("Student Name: " + students[i]);


                for (int j = 0; j < 3; j++) {


                    System.out.println(
                            "Subject " + (j + 1) +
                                    ": " + grades[i][j] +
                                    " (" + getLetterGrade(grades[i][j]) + ")"
                    );


                }


                found = true;
                break;

            }


        }


        if (!found) {

            System.out.println("Student not found.");

        }

    }



    public static void countPassed(String students[], int grades[][]) {


        int count = 0;


        for (int i = 0; i < students.length; i++) {


            int sum = 0;


            for (int j = 0; j < 3; j++) {

                sum += grades[i][j];

            }


            double average = sum / 3.0;


            if (average >= 50) {

                count++;

            }


        }


        System.out.println("Passed Students = " + count);

    }




    public static void calculateSubjectAverage(int grades[][]) {


        for (int j = 0; j < 3; j++) {


            int sum = 0;


            for (int i = 0; i < 5; i++) {

                sum += grades[i][j];

            }


            double average = sum / 5.0;


            System.out.println(
                    "Subject " + (j + 1) +
                            " Average = " + average
            );


        }


    }



    public static void highestGrade(int grades[][]) {


        for (int j = 0; j < 3; j++) {


            int max = grades[0][j];


            for (int i = 1; i < 5; i++) {


                if (grades[i][j] > max) {

                    max = grades[i][j];

                }

            }


            System.out.println(
                    "Highest grade in Subject " +
                            (j + 1) + " = " + max
            );


        }


    }



    public static String getLetterGrade(int grade) {


        if (grade >= 85)

            return "A";

        else if (grade >= 75)

            return "B";

        else if (grade >= 65)

            return "C";

        else if (grade >= 50)

            return "D";

        else

            return "F";

    }



    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);


        String students[] = new String[5];

        int grades[][] = new int[5][3];



        readData(students, grades, input);



        int choice;


        do {


            showMenu();


            choice = input.nextInt();

            input.nextLine();



            switch (choice) {


                case 1:

                    displayNames(students);
                    break;



                case 2:

                    displayData(students, grades);
                    break;



                case 3:

                    searchStudent(students, grades, input);
                    break;



                case 4:

                    countPassed(students, grades);
                    break;



                case 5:

                    calculateSubjectAverage(grades);
                    break;



                case 6:

                    highestGrade(grades);
                    break;



                case 0:

                    System.out.println("Exit...");
                    break;



                default:

                    System.out.println("Invalid choice.");

            }



        } while (choice != 0);



        input.close();

    }

}