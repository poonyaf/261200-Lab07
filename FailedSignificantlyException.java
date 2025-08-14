import java.util.Scanner;

public class FailedSignificantlyException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a series of scores using comma to separate (e.g. 30,20,40) : ");
        String scoreInput = sc.nextLine();

        try {
            //Parsing the input string into an array of integers
            String[] scoreArr = scoreInput.split(",");
            int[] scoreArrSplit = new int[scoreArr.length];
            for (int i = 0; i < scoreArr.length; i++) {
                scoreArrSplit[i] = Integer.parseInt(scoreArr[i].trim()); //trim() is added to remove spaces
            }

            //For parsing testing
//        for (int n : size) {
//            System.out.println(n);

            StudentGrades studentGrades = new StudentGrades();
            double studentAvgGrade = studentGrades.calculateAverage(scoreArrSplit);
            System.out.println("Students' Grade Average : " + studentAvgGrade);

        } catch (NumberFormatException e) { //If the user enters non-numeric input. Print an informative error message.
            System.out.println("Number Format Exception : Non-numeric input");
        } catch (IllegalArgumentException e) { //For the validation errors defined in calculateAverage. Print the exception message.
            System.out.println("Illegal Argument Exception");
        } finally {
            sc.close(); //Scanner is closed
            System.out.println("Grade calculation process concluded.");
        }
        }
    }