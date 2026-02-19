import java.util.Scanner;

public class Project3 {

    public static String getGrade(int mark) {
        if (mark >= 80 && mark <= 100) {
            return "A";
        } else if (mark >= 70 && mark < 80) {
            return "B";
        } else if (mark >= 60 && mark < 70) {
            return "C";
        } else if (mark >= 50 && mark < 60) {
            return "D";
        } else if (mark >= 0 && mark < 50) {
            return "F";
        } else {
            return "Invalid Mark";
        }
    }

    public static int calculateTotal(int[] marks) {
        int sumAll = 0;

        for (int i = 0; i < marks.length; i++) {
            sumAll += marks[i];
        }

        return sumAll;
    }

    public static double calculateAverage(int total, int length) {
        return (double) total / length;
    }

    public static int findHighest(int[] marks) {
        int highNum = marks[0];

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] > highNum) {
                highNum = marks[i];
            }
        }

        return highNum;
    }

    public static int findLowest(int[] marks) {
        int lowNum = marks[0];

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < lowNum) {
                lowNum = marks[i];
            }
        }

        return lowNum;
    }


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int[] mark = new int[5];
        int totalMark, highMark, lowMark, passNum = 0, failNum = 0;
        double avgMark;

        System.out.print("============ STUDENT RESULT SYSTEM ============");
        System.out.print("\nEnter marks for 5 students\n\n");

        for (int i = 0; i < mark.length; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            mark[i] = input.nextInt();
        }

        System.out.print("\n\n========== RESULT ==========");

        for (int i = 0; i < mark.length; i++) {
            System.out.print("\nStudent " + (i + 1) + " - Mark: " + mark[i] + " - Grade: " + getGrade(mark[i]));

            if (mark[i] >= 50) {
                passNum++;
            }

            if (mark[i] < 50) {
                failNum++;
            }
        }

        totalMark = calculateTotal(mark);
        avgMark = calculateAverage(totalMark, mark.length);
        highMark = findHighest(mark);
        lowMark = findLowest(mark);

        System.out.print("\n\n\n========== SUMMARY ==========");
        System.out.print("\nTotal Marks          : " + totalMark);
        System.out.print("\nAverage Marks        : " + avgMark);
        System.out.print("\nHighest Mark         : " + highMark);
        System.out.print("\nLowest Mark          : " + lowMark);
        System.out.print("\nTotal Pass           : " + passNum);
        System.out.print("\nTotal Fail           : " + failNum);
        System.out.print("\n==============================");
    }
}
