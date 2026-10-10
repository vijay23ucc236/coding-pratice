
package javaapplication32;


public class JavaApplication32 {

   
    public static void main(String[] args) {
      
        
        int arr[]={14,23,35,40,49,52,63,77};
        
       int  count =0;
       
        for (int i = 0; i <arr.length; i++) {
            
            if(arr[i]%7==0)
            {
             System.out.println("number : " + arr[i] );

            count++;
            
            }
            
        }
                    System.out.println("count =" + count );

    }
    
}
