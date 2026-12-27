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
        //Hollow Rectangle
        System.out.println("*Hollw Rectangle*");
        int position= input.nextInt();
        for(int i2=1;i2<=position;i2++){
            for(int j2=0;j2<position+1;j2++){
                if(i2==1||i2==position||j2==0||j2==position){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
                
            
                
            }
            System.out.println();
        }
        //Half pyramid Pattern 
        System.out.println("*Half pyramid*");
        for(int i3=1;i3<=value;i3++){
            for(int j3=1;j3<=i3;j3++){
                System.out.print("*");
            }
            System.out.println();
        }
        // Inverted Half-Pyramid
        System.out.println("*Inverted Half pyramid*");
        for(int i4=1;i4<=value;i4++){
            for(int j4=value;j4>=i4;j4--){
                System.out.print("*");
            }
            System.out.println();
        }
        // Rotated Inverted Half pyramid
        System.out.println("*Rotated Inverted Half pyramid*");
        for(int i5=1;i5<=value;i5++){
            for(int k=1;k<=value-i5;k++){
                System.out.print(" ");
            }
            for(int j5=1;j5<=i5;j5++){
                System.out.print("*");

        }
        System.out.println();
    }
    // Half pyramid with Numbers
    System.out.println("*Half pyramid with Numbers*");
    int numbers=1;
    for(int i6=1;i6<=value;i6++){
        for(int j6=1;j6<=i6;j6++){
            System.out.print(numbers);
            numbers++;
        }
        numbers=1;
        System.out.println();
    }
    // Inverted Half pyramid With Numbers
    System.out.println("*Inverted Half pyramid with Numbers*");
    for(int i7=1;i7<=value;i7++){
        for(int j7=value;j7>=i7;j7--){
            System.out.print(numbers);
            numbers++;
        }
        numbers=1;
        System.out.println();
    }
    // Floyd triangle
    int num=1;
    System.out.println("FLoyd's Triangle");
    for(int i8=1; i8<=value; i8++){
        for(int j8=1; j8<=i8;j8++){
            System.out.print(" "+num);
            num++;
        }
        System.out.println();
    }
    // o-1 Triangle
    System.out.println("0-1 Triangle");
    //int no=0;
    for(int i9=1; i9<=value; i9++){
        for(int j9=1; j9<=i9;j9++){
            if(((i9%2==0) && (j9%2!=0))||(i9%2!=0)&&(j9%2==0)){
            System.out.print("0");
            }
            else{
                System.out.print("1");
            }

            
        }
        System.out.println();
    }
    // o-1 Triangle
    System.out.println("0-1 Triangle");
    //int no=0;
    for(int i9=1; i9<=value; i9++){
        for(int j9=1; j9<=i9;j9++){
            int sum=19+j9;
            if(sum%2==0){
            System.out.print("1");
            }
            else{
                System.out.print("0");
            }

            
        }
        System.out.println();
    }

      

input.close(); 
    }
   
}
