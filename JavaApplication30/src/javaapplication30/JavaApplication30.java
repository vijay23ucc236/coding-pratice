
package javaapplication30;


import java.util.Scanner;
public class JavaApplication30 {

    public static void main(String[] args) {
       
        Scanner Sc =new Scanner(System.in);
        System.out.println("enter the number :  ");
        int[] size = new int[5];
      int   total =0;
       int max=0;
        for (int i = 0; i <size.length; i++) {
            
            System.out.println("enter the values : ");
            size[i]=Sc.nextInt();
            
            total += size[i];
           
            if(size[i]>max)
            {
                
                max=size[i];
            }
            
            System.out.println("total number + total");
                        System.out.println("maxmimum number + max");

            
            
            
        }
        
    }
    
}
