
package javaapplication33;


public class JavaApplication33 {

    public static void main(String[] args) {
       
        
        
        int arr[] ={12000,5000,1500,18000,3500};
        
        int max =0;
        
        
        for (int i = 0; i <arr.length; i++) {
            
            if(arr[i]>max)
            {
            max = arr[i];
               
        }
           
            
        }
        System.out.println("maximum ; " + max);
    }
    
}
