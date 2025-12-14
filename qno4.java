import java.util.Scanner;

/**
 * Write a description of class qno4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qno4
{
    
    public static void main(String[] args){
        int[] scores={10,20,30,40,50};
        for(int i=0; i< scores.length; i++){
        System.out.println(scores[i]);
    }
    int sum=0;
    for(int num : scores ){
        sum+= num;
    }
    System.out.println("Sum = " + sum);
    
    for (int num : scores) {
    sum += num;
}
    double average = (double) sum / scores.length;
    System.out.println("Average = " + average);
    
    int highest = scores[0];
    int lowest = scores[0];
    for (int score : scores) {
    if (score > highest) {
        highest = score;
    }
    if (score < lowest) {
        lowest = score;
    }
}
    System.out.println("Highest score = " + highest);
    System.out.println("Lowest score = " + lowest);
    
    
    Scanner input=new Scanner(System.in);
    System.out.println("Pass me the length for an array");
    int len=input.nextInt();
    int[] score=new int[len];
    
    for(int i=0; i<score.length; i++)
    {
        System.out.println("value for index: "+ i);
        score[i]=input.nextInt();
    }
     for(int i=0; i< score.length; i++){
        System.out.println(score[i]);
    }
    
    
     int sum1=0;
    for(int num : score ){
        sum1+= num;
    }
    System.out.println("Sum = " + sum);
    
   
    double average1 = (double) sum / score.length;
    System.out.println("Average = " + average);
    
    int highest1 = score[0];
    int lowest1 = score[0];
    for (int score1 : score) {
    if (score1 > highest1) {
        highest1 = score1;
    }
    if (score1 < lowest1) {
        lowest1 = score1;
    }
}
    System.out.println("Highest score = " + highest);
    System.out.println("Lowest score = " + lowest);

}
}  
    
    
        
   