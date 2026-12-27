import java.util.Scanner;
public class patterns {
    static void main(String args[]){
        Scanner input=new Scanner(System.in);
        //Patterns 
        System.out.println("\t\t\t**Pattern Problems:**");
        //Solid Rectangle
        System.out.println("*Solid Rectangle:*");
        int value=input.nextInt();
        for(int i=0;i<value;i++){
            for(int j=0; j<value; j++){
                System.out.print("*");
            }
            System.out.print("\n");
        }


    }
    
}
