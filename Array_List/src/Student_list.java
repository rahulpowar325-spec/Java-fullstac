import java.util.ArrayList;
import java.util.Scanner;


public class Student_list
{
    public static void main(String[]args)
     {
        ArrayList<String> student =new ArrayList<String>();

            student.add("rahul");
            student.add("rohan");
            student.add("abhay");
            System.out.println(student.get(1));
            for (String n : student){
                System.out.println(n);
            }

//            -------------------------------------------------------------------------------------
            int[] number ={1,2,3,45,6,6,7};
            for(int n : number){
                System.out.println(n*n);
            }
            System.out.println(number.length);
//            ---------------------------------------------------------------------------------------

            int[] numberofuser = new int[5];
            Scanner sc= new Scanner(System.in);
                for(int i=0; i< numberofuser.length;i++){
                    System.out.println("Enter number ");
                    numberofuser[i]=sc.nextInt();

            }
                for(int n : numberofuser){
                    System.out.println(n+5);
                }
        //----------------------------------------------------------------------------------------
                int sum=0 ;
                for ( int n : number){
                    sum=sum+n;
                }
                System.out.println("Addition of number "+sum);
                double average=(double)sum/number.length;
                System.out.println("Average of number is "+average);
//                -----------------------------------------------------------------------------------


    }
}
