import java.util.Scanner;
class phase3{
    public static void main(String args[]){
        Scanner input= new Scanner(System.in);
        //conditional statement 
        int Num1= input.nextInt();
        int Num2= input.nextInt();
        if(Num1==Num2){
            System.out.println("BOth are equal");
        }
        else if(Num1>Num2){
            System.out.println("Num1 is grater than Num2");
        }
         else if(Num2>Num1){
            System.out.println("Num2 is grater than Num1");
        }
        else{
            System.out.println("Enter valid number");
        }
        


    }
}