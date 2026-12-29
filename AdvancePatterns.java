import java.util.Scanner;
public class AdvancePatterns {
    static void main(String args[]){
        Scanner input=new Scanner(System.in);
        System.out.println("\t\t**Advance Patterns**");
        //ButterFly
        System.out.println("**Butterfly**");
        int n=input.nextInt();
        //upper-Half
        for(int i=1; i<=n; i++){
            
            for(int j=1;j<=i;j++){
                System.out.print("*");

            }
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }
            for(int l=1;l<=i;l++){
                System.out.print("*");
            }
            System.out.println();     
        }
        //lower-Half
            for(int i=1; i<=n; i++){
            
            for(int j=n;j>=i;j--){
                System.out.print("*");

            }
            for(int k=2;k<2*i;k++){
                System.out.print(" ");
            }
            for(int l=n;l>=i;l--){
                System.out.print("*");
            }
            System.out.println();     
        }
        // Solid Rhombus
        System.out.println("*Solid Rhombus*");
        for(int i=1;i<=n;i++){
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //NUmber Pyramid
        System.out.println("*Number Pyramid*");
        for(int i=1;i<=n;i++){
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
            
        }
        //palindrmic Pattern

      System.out.println("Palindromic Pattern");
        
        for(int i=1;i<=n;i++){
            for(int k=1;k<=n-i;k++){
                System.out.print("  ");
            }
            for(int j=i;j>=1;j--){
                System.out.print( j + " ");
                
            }
            for(int l=2;l<=i;l++){
                System.out.print( l + " ");
            }
            
            System.out.println();

        }
        //Diamond Pattern
        System.out.println("Diamond Pattern");
        // upper-half
        for(int i=1;i<=n;i++){
            for(int k=1;k<=n-i;k++){
                System.out.print("  ");
            }
            for(int j=1;j<=i+i-1;j++){
                System.out.print(" *");
            }
            System.out.println();
        }
        // lower-half
     for(int i=n;i>=1;i--){
            for(int k=1;k<=n-i;k++){
                System.out.print("  ");
            }
            for(int j=1;j<=i+i-1;j++){
                System.out.print(" *");
            }
            System.out.println();
        }

    

     
input.close();
    }
    
}
