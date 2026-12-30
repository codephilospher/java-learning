import java.util.Scanner;
class phase4{
    public static void Sum2numbers(int n,int m){
        System.out.println("Sum of "+n+" and "+m+" is :"+(n+m));
        return;
    }
 
    
    public static void main(String args[]){
        System.out.println("\t\t**Functions**");
        Scanner input=new Scanner(System.in);
        int num1=input.nextInt();
        int num2= input.nextInt();
        double n=4;
        double m=3;
        Sum2numbers(num1, num2);
      
        input.close();

    }
}