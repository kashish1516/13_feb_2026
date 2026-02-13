import java.util.Scanner;
public class CheckNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int x=sc.nextInt();
        if(x>0)
        {
            if(x%2==0)
            {
                System.out.println("Even Number.");
            }
            else{
                System.out.println("Odd Number.");
            }
        }
        else 
        {
            if(x<0)
            {
              System.out.println("Negative number.");
            }
            else
            {
              System.out.println("You have entered Zero!");
            }
        }
        
    }
    }