import java.util.Scanner;

/**
 * Write a description of class qno6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qno6
{
    public static void main(String[] args)
    {
       Scanner sc = new Scanner(System.in);
       int[][] marks = new int[2][2];
     for (int i = 0; i < 2; i++) {
            System.out.println("Enter marks for Student " + (i + 1) + ":");
            for (int j = 0; j < 2; j++) {
                if (j == 0) {
                    System.out.print("Nepali: ");
                } else {
                    System.out.print("English: ");
                }
                marks[i][j] = sc.nextInt();
            }
        }
        System.out.println("\nMarks Table:");
        System.out.println("Student\tNepali\tEnglish");
        for (int i = 0; i < 2; i++) {
            System.out.print((i + 1) + "\t");
            for (int j = 0; j < 2; j++) {
                System.out.print(marks[i][j] + "\t");
            }
            System.out.println();
        }
        int m=1;
        int total=0;
        System.out.println("\t\ttotal marks");
        for(int i=0; i<marks.length; i++){
            System.out.print("Student."+m);
            for (int j=0; j<marks[i].length; j++)
            {
                total=total+marks[i][j];
                
            }
            System.out.println("\t"+total);
        
        total=0;
        m++;
    } 
    }
}