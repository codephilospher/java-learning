import java.util.Scanner;
class phase5{
    public static void main(String args[]){
        System.out.println("\t\t**Arrays**");
        Scanner input= new Scanner(System.in);
        int n = input.nextInt();
        int num[]=new int[n];
        //input
        for(int i=0; i<n; i++){
            num[i]=input.nextInt();
           
        }
        //output
           for(int i=0; i<n; i++){
            System.out.println(num[i]);
          
        }
        //Index fetching System
        System.out.println("*Index fetching System*");
        System.out.println("Input no of elements");
        int number=input.nextInt();
        int arr[]=new int[number];
       
        for(int i=0; i<number; i++){
             System.out.print("Enter elements of array: ");
            arr[i]=input.nextInt();
        }
        System.out.println("Enter the no you want to search");
        int search=input.nextInt();
        for(int i=0; i<n; i++){
            if(search==arr[i]){
                System.out.println("Index of "+search+" is "+i);
            }
        
        }
        // 2-D array
        System.out.println("\t\t**2-D Array");
        int rows=input.nextInt();
        int col=input.nextInt();
        //Declaration
        int array[][]=new int[rows][col];
        //input
        for(int i=0; i<rows;i++){
            for(int j=0; j<col; j++){
                 System.out.print("Enter your element: ");
            
                array[i][j]=input.nextInt();
               
            }
        }
        //output
         for(int i=0; i<rows;i++){
            for(int j=0; j<col; j++){
               System.out.println("your elements at index "+"("+i+","+j+")"+" is "+array[i][j]);
            }
        }

        

        input.close();
    

    


        }
    }
