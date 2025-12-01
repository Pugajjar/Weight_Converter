// craeting the weight converter application using java


import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);


       Double weight;
       Double newWeight;
       int choice;

       // now giving the display to show the option to the user

        System.out.println("---------------------------------------------------------------------------------");
        System.out.println("Welcome to the Weight converter ");
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println("-> 1: KG to LBS");
        System.out.println("-> 2: LBS to KG");

        System.out.println("---------------------------------------------------------------------------------");
        System.out.println("You have to choose from the option (e.g : 1)");


        System.out.print("Enter your desired option :");
        choice= scanner.nextInt();


        if(choice== 1){
            System.out.print("Enter the weight in LBS :");
            weight= scanner.nextDouble();
            newWeight= weight * 0.453592;
            System.out.println("==============================================================================");
            System.out.println("The converted weight LBS to KGS is :"+newWeight);
            System.out.println("==============================================================================");

        }
        else if(choice== 2){
            System.out.print("Enter the weight in KGS :");
            weight= scanner.nextDouble();
            newWeight= weight * 2.20462;
            System.out.println("==============================================================================");
            System.out.println("The converted weight KGS to LBS is :"+newWeight);
            System.out.println("==============================================================================");

        }
        else{
            System.out.println("Enter the valid Token !!!");
        }

        scanner.close();

    }
}