
//IDRISSA MTOMEYO NCE/NG/SCI/156/23
import java.util.Scanner;
public class Aver{
    public static void main(String[] args){
         Scanner scanner = new Scanner(System.in);

         //declaring the variables
         int num1,num2,num3,num4,average;

         //take number from user
         System.out.println("Enter num1: ");
         num1 = scanner.nextInt();

         System.out.println("Enter num2: ");
         num2 = scanner.nextInt();

         System.out.println("Enter num3: ");
         num3 = scanner.nextInt();

         System.out.println("Enter num4: ");
         num4 = scanner.nextInt();

         //calculate the average of the number
         average = ((num1 + num2 + num3 + num4) / 4);

         //display the results
         System.out.println("the avarage number of 4 numbers" + " " +"is" + " " + average);

    }
}