import java.util.Scanner;

/**
 * Write a description of class qno3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qno3
{
    public static void main(String[] args)
    {
        
        String[] students = {"Saroj", "Sushant", "Ujjwal", "Rabina", "Sandesh"};

        
        System.out.println(" Student List:");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
        System.out.println("Name at index   2 is " + students[2]);
        
System.out.println("\nName at index 2: " + students[2]);

       
        students[4] = "Kristina";
        System.out.println("Updated name at index 4: " + students[4]);

       
        Scanner sc = new Scanner(System.in);
        System.out.print("pass and index for which you want to update: ");
        String newName = sc.nextLine();
        students[1] = newName;

        System.out.println("Updated Student List:");
        for (String name : students) {
            System.out.println(name);
        
        
        }

    }
}
