import java.util.*;
class phase2 {
    public static void main(String args[]){
        //output
        System.out.println("\t\t\t\b****PHASE 2:BASIC JAVA****");
        //variable
        String Name = "Shiv";
        int Section = 10;
        //input
        Scanner input= new Scanner(System.in);
        System.out.print("Enter your Language :");
        String Language= input.nextLine();
        System.out.print("Enter your Phase:");
        int phase= input.nextInt();
        //Result
        System.out.println("Good Morning! "+Name);
        System.out.println("your section "+Section);
        System.out.println("Your Language is: "+Language);
        System.out.println("Your Phase is: "+phase);
        input.close();
        





    }
    
}
