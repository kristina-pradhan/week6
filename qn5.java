import java.util.Scanner;

/**
 * Write a description of class qn5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qn5
{
    

    public static void main(String[] args) {

       
        String[] districts = {"Morang", "Kathmandu", "Kaski", "Sindhuli"};

       
        System.out.println("Initial Districts:");
        for (int i = 0; i < districts.length; i++) {
            System.out.println((i + 1) + ". " + districts[i]);
        }

        Scanner sc = new Scanner(System.in);

        
        System.out.print(" \nhow many districts do you want to change: ");
        int n = sc.nextInt();
        sc.nextLine();
    

        String[] newDistricts = new String[n];

        System.out.println("Enter district names:");
        for (int i = 0; i < n; i++) {
            System.out.print("District " + (i + 1) + ": ");
            newDistricts[i] = sc.nextLine();
        }

        
        System.out.println("Updated Districts:");
        for (int i = 0; i < newDistricts.length; i++) {
            System.out.println((i + 1) + ". " + newDistricts[i]);
        }

 
    }
}
