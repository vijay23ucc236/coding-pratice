package JavaApplication42;
import java.util.Scanner;
public class JavaApplication42 {
    
    
   static String checkChar( char ch){
    if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
    {
    
    return "vowel";
    }
    else if (ch>='a'&&ch<='z')
    
    {
     return "consonant" ;  
    }
    else if (ch>='0'&&ch<='9')
    {
        return "digit";
    }
    
    else 
    {
    return "special characters";
    }
        }

public static void main(String []args)
{

      
        Scanner Sc = new Scanner(System.in);
        
        System.out.println("enter the Characters: ");
        char ch=Sc.next().charAt(0);
        
        String result=checkChar(ch);
        System.out.println(result);
        
        
    }
    
}
//||ch>='A'&&ch<='Z')