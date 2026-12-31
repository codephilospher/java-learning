import java.util.Scanner;
class phase5{
    public static void main(String args[]){
        System.out.println("\t\t**Arrays**");
        Scanner input= new Scanner(System.in);
        int n = input.nextInt();
        int num[]=new int[n];
        for(int i=0; i<n; i++){
            num[i]=input.nextInt();
           
        }
           for(int i=0; i<n; i++){
            System.out.println(num[i]);
           
        }


        }
    }
