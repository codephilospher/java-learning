import java.util.Scanner;
class phase3{
    public static void main(String args[]){
        Scanner input= new Scanner(System.in);

        //conditional statement 

        System.out.println("\t\t*** Conditonal Statements ***");
        System.out.print("Enter First NO: ");
        int Num1= input.nextInt();
         System.out.print("Enter Second NO: ");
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

        // switch case statement
        
        System.out.println("\t\t***Switch Case***");
        System.out.print("Enter First NO: ");
        double operand1= input.nextInt();
        System.out.print("Enter Second NO: ");
        double operand2= input.nextInt();
        System.out.print("Enter your operator +,-,*,/: ");
        char operator= input.next().charAt(0);
        switch(operator){
            case '+':
                System.out.println("Sum of "+operand1+"+"+operand2+" is:"+(operand1+operand2));
                break;
            case '-':
                 System.out.println("Diff of "+operand1+"-"+operand2+" is:"+(operand1-operand2));
                break;
            case '*':
                System.out.println("product of "+operand1+"*"+operand2+" is:"+(operand1*operand2));
                break;
            case '/':
                if(operand2!=0){
                 System.out.println("Quotient of "+operand1+"/"+operand2+" is:"+(operand1/operand2));
                break;
                }
                else{
                    System.out.println("Cannot Divide by Zero");
                    break;
                }


            default:
                System.out.println("Invalid input");
        }

        // loop Statement 
      System.out.println("\t\t**For Loop**");
      for(int Number=1; Number<11; Number++){
        System.out.println("Number is: "+Number);
      }
      // while loop
      System.out.println("\t\t**While Loop**");
      int Num=1;
      while(Num<11){
        System.out.println("Number is: "+Num);
        Num++;
      }
      // DO-while loop
      System.out.println("\t\t**DO-while loop**");
      int no=1;
      do{
        System.out.println("Number is "+no);
        no++;
      }while(no<11);
      // Table using loop
      System.out.println("\t\t**Table**");
      System.out.print("Enter No: ");
      int table= input.nextInt();
      int simple=1;
      while(simple<11){
        System.out.println(table+" * "+simple+" = "+(table*simple));
        simple++;

      }


        

input.close();
    }
}