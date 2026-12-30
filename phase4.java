import java.util.Scanner;
class phase4{
    public static void Sum2numbers(int n,int m){
        System.out.println("Sum of "+n+" and "+m+" is :"+(n+m));
        return;
    }
    public static int Factorial(int n){
        if(n==1){
            return 1;
        }
        return n*Factorial(n-1);
    }
    public static Double power(Double n, Double m){
        return Math.pow(n,m);
    }
    public static  int GCD(int n, int m){
        while(m!=0){
            if(n>m){
                n=n-m;
            }
            else{
                m=m-n;
            }
            
        }
        if(m==0){
            return n;
        }
        else
            return m;
        


    }
    public static int fib(int n){
        if(n<=1){
            return n;
        }
        return fib(n-1)+fib(n-2);
    }
    public static void main(String args[]){
        System.out.println("\t\t**Functions**");
        Scanner input=new Scanner(System.in);
        int num1=input.nextInt();
        int num2= input.nextInt();
        double n=4;
        double m=3;
        Sum2numbers(num1, num2);
        System.out.println("Factorial of "+num2 +" : "+Factorial(num2));
        System.out.println("Power of"+ n +"over"+ m+"= "+power(n,m));
        System.out.println(GCD(num1, num2));
        System.out.println(fib(num2));
        input.close();

    }
}